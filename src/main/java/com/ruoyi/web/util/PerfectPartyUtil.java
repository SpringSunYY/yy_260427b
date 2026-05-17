//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.util;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.web.mapper.*;
import com.ruoyi.web.pojo.DTO.PerfectMeetingVo;
import com.ruoyi.web.pojo.DTO.*;
import com.ruoyi.web.pojo.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.*;
import java.util.*;
import java.util.stream.Collectors;

@Component
public class PerfectPartyUtil {

    @Autowired
    private PerfectPartyMapper perfectPartyMapper;
    @Autowired
    private PerfectPeopleManagementMapper perfectPeopleManagementMapper;
    @Autowired
    private PerfectBusinessManagementMapper perfectBusinessManagementMapper;
    @Autowired
    private PerfectThreeWorkOpenMapper perfectThreeWorkOpenMapper;
    @Autowired
    private PerfectLandscapingMapper perfectLandscapingMapper;
    @Autowired
    private PerfectBacklogMapper perfectBacklogMapper;
    @Autowired
    private PerfectRedAndYellowRollMapper perfectRedAndYellowRollMapper;
    @Autowired
    private PerfectTransformSocialTraditionsMapper perfectTransformSocialTraditionsMapper;
    @Autowired
    private PerfectContradictionMapper perfectContradictionMapper;
    @Autowired
    private PerfectBuildingManagementMapper perfectBuildingManagementMapper;
    @Autowired
    private PerfectDictMapper perfectDictMapper;
    @Autowired
    private PerfectMeetingMapper perfectMeetingMapper;
    @Autowired
    private PerfectReliefMapper perfectReliefMapper;
    @Autowired
    private PerfectWorkMapper perfectWorkMapper;
    @Autowired
    private PerfectCreateThreeZerosMapper perfectCreateThreeZerosMapper;
    @Autowired
    private PerfectConvenienceMapper perfectConvenienceMapper;
    @Autowired
    private PerfectOperateMapper perfectOperateMapper;
    @Value("${minio.bucketName}")
    private String bucketName;
    @Autowired
    private MinioUtil minioUtil;
    @Autowired
    private PerfectPropertyManagementMapper perfectPropertyManagementMapper;


    public PerfectPartyVoo partyCountList(String type) {
        Map<String, Integer> map = new HashMap<>();
        LambdaQueryWrapper<PerfectParty> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PerfectParty::getRetireState, "否")
//                .eq(PerfectParty::getContactState, "否")
//                .eq(PerfectParty::getUserState, "正常")
                .eq(PerfectParty::getState, "正常");
        List<PerfectParty> perfectParties = this.perfectPartyMapper.selectList(wrapper);
        PerfectPartyVoo perfectPartyVoo = new PerfectPartyVoo();
        String[] x = new String[]{"正式党员", "预备党员", "发展对象", "积极分子"};
        Integer[] y = new Integer[]{0, 0, 0, 0};
        if (null != perfectParties && !perfectParties.isEmpty()) {
            Integer i = 1;
            if ("category".equals(type)) {
                for (PerfectParty perfectParty : perfectParties) {
                    String category = perfectParty.getCategory();
                    if (map.isEmpty()) {
                        map.put(category, i);
                    } else {
                        int j = 0;

                        for (Map.Entry<String, Integer> entry : map.entrySet()) {
                            String key = entry.getKey();
                            if (key.equals(category)) {
                                Integer value = entry.getValue();
                                entry.setValue(value + 1);
                                j = 1;
                                break;
                            }
                        }

                        if (j == 0) {
                            map.put(category, i);
                        }
                    }
                }
            }

            Integer a1 = map.get("正式党员");
            if (a1 != null) {
                y[0] = a1;
            }

            Integer a2 = map.get("预备党员");
            if (a2 != null) {
                y[1] = a2;
            }

            Integer a3 = map.get("发展对象");
            if (a3 != null) {
                y[2] = a3;
            }

            Integer a4 = map.get("积极分子");
            if (a4 != null) {
                y[3] = a4;
            }

            perfectPartyVoo.setX(x);
            perfectPartyVoo.setY(y);
            return perfectPartyVoo;
        } else {
            perfectPartyVoo.setX(x);
            perfectPartyVoo.setY(y);
            return perfectPartyVoo;
        }
    }

    public PerfectPeopleManagementVoo populationCountList(String type) throws ParseException {
        Map<String, Integer> map = new HashMap<>();
        LambdaQueryWrapper<PerfectPeopleManagement> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PerfectPeopleManagement::getDie, 0)
                .eq(PerfectPeopleManagement::getEmigration, 0);
        List<PerfectPeopleManagement> perfectPeopleManagements = this.perfectPeopleManagementMapper.selectList(wrapper);
        PerfectPeopleManagementVoo perfectPeopleManagementVoo = new PerfectPeopleManagementVoo();
        String[] x = new String[]{"人口总数", "男", "女", "未知", "适婚男", "适婚女"};
        Integer[] y = new Integer[]{0, 0, 0, 0, 0, 0};
        if (null != perfectPeopleManagements && !perfectPeopleManagements.isEmpty()) {
            map.put("人口总数", perfectPeopleManagements.size());
            Integer i = 1;
            LambdaQueryWrapper<PerfectDict> wrapper1 = new LambdaQueryWrapper<>();
            wrapper1.eq(PerfectDict::getDictState, "male_marriageable_age");
            List<PerfectDict> perfectDicts = this.perfectDictMapper.selectList(wrapper1);
            Optional<PerfectDict> max = perfectDicts.stream().max(Comparator.comparing(PerfectDict::getDictValue));
            String dictValue = "0";
            if (max.isPresent()) {
                dictValue = max.get().getDictValue();
            }

            int maleAgeMax = Integer.parseInt(dictValue);
            Optional<PerfectDict> min = perfectDicts.stream().min(Comparator.comparing(PerfectDict::getDictValue));
            String dictValue1 = "0";
            if (min.isPresent()) {
                dictValue1 = min.get().getDictValue();
            }

            int maleAgeMin = Integer.parseInt(dictValue1);
            LambdaQueryWrapper<PerfectDict> wrapper2 = new LambdaQueryWrapper<>();
            wrapper2.eq(PerfectDict::getDictState, "female_marriageable_age");
            List<PerfectDict> perfectDicts1 = this.perfectDictMapper.selectList(wrapper1);
            Optional<PerfectDict> max1 = perfectDicts1.stream().max(Comparator.comparing(PerfectDict::getDictValue));
            String dictValue2 = "0";
            if (max1.isPresent()) {
                dictValue2 = max1.get().getDictValue();
            }

            int femaleAgeMax = Integer.parseInt(dictValue2);
            Optional<PerfectDict> min1 = perfectDicts1.stream().min(Comparator.comparing(PerfectDict::getDictValue));
            String dictValue13 = "0";
            if (min1.isPresent()) {
                dictValue13 = min1.get().getDictValue();
            }

            int femaleAgeMin = Integer.parseInt(dictValue13);
            int maleCount = 0;
            int femaleCount = 0;
            if ("sex".equals(type)) {
                for (PerfectPeopleManagement perfectPeopleManagement : perfectPeopleManagements) {
                    String sex = perfectPeopleManagement.getSex();
                    String birthday = perfectPeopleManagement.getBirthday();
                    int age = getAge(birthday);
                    if (map.isEmpty()) {
                        map.put(sex, i);
                    } else {
                        int j = 0;

                        for (Map.Entry<String, Integer> entry : map.entrySet()) {
                            String key = entry.getKey();
                            if (key.equals(sex)) {
                                Integer value = entry.getValue();
                                entry.setValue(value + 1);
                                j = 1;
                                break;
                            }
                        }

                        if (j == 0) {
                            map.put(sex, i);
                        }
                    }

                    if ("男".equals(sex) && maleAgeMin <= age && age <= maleAgeMax && maleAgeMax != 0) {
                        ++maleCount;
                        y[4] = maleCount;
                    } else if ("女".equals(sex) && femaleAgeMin <= age && age <= femaleAgeMax && femaleAgeMax != 0) {
                        ++femaleCount;
                        y[5] = femaleCount;
                    } else if (maleAgeMax == 0) {
                        y[4] = 0;
                    } else if (femaleAgeMax == 0) {
                        y[5] = 0;
                    }
                }
            }

            Integer a1 = map.get("人口总数");
            if (a1 != null) {
                y[0] = a1;
            }

            Integer a2 = map.get("男");
            if (a2 != null) {
                y[1] = a2;
            }

            Integer a3 = map.get("女");
            if (a3 != null) {
                y[2] = a3;
            }

            Integer a4 = map.get("未知");
            if (a4 != null) {
                y[3] = a4;
            }

            perfectPeopleManagementVoo.setX(x);
            perfectPeopleManagementVoo.setY(y);
            return perfectPeopleManagementVoo;
        } else {
            perfectPeopleManagementVoo.setX(x);
            perfectPeopleManagementVoo.setY(y);
            return perfectPeopleManagementVoo;
        }
    }

    public PerfectBusinessManagementVoo businessManagementCountList(String type) {
        Map<String, Integer> map = new HashMap<>();
        LambdaQueryWrapper<PerfectBusinessManagement> wrapper = new LambdaQueryWrapper<>();
        List<PerfectBusinessManagement> perfectBusinessManagements = this.perfectBusinessManagementMapper.selectList(wrapper);
        PerfectBusinessManagementVoo perfectBusinessManagementVoo = new PerfectBusinessManagementVoo();
        if (null != perfectBusinessManagements && !perfectBusinessManagements.isEmpty()) {
            int i = 1;
            if ("industryInvolved".equals(type)) {
                for (PerfectBusinessManagement perfectBusinessManagement : perfectBusinessManagements) {
                    String industryInvolved = perfectBusinessManagement.getIndustryInvolved();
                    if (map.isEmpty()) {
                        map.put(industryInvolved, i);
                    } else {
                        int j = 0;

                        for (Map.Entry<String, Integer> entry : map.entrySet()) {
                            String key = entry.getKey();
                            if (key.equals(industryInvolved)) {
                                Integer value = entry.getValue();
                                entry.setValue(value + 1);
                                j = 1;
                                break;
                            }
                        }

                        if (j == 0) {
                            map.put(industryInvolved, i);
                        }
                    }
                }

                int size = map.size() + 1;
                String[] x = new String[size];
                Integer[] y = new Integer[size];
                x[0] = "企业数量";
                y[0] = perfectBusinessManagements.size();
                int j = 1;

                for (Map.Entry<String, Integer> entry : map.entrySet()) {
                    String key = entry.getKey();
                    Integer value = entry.getValue();
                    x[j] = key;
                    y[j] = value;
                    ++j;
                }

                perfectBusinessManagementVoo.setX(x);
                perfectBusinessManagementVoo.setY(y);
            } else if ("employment".equals(type)) {
                int employmentCount = 0;

                for (PerfectBusinessManagement perfectBusinessManagement : perfectBusinessManagements) {
                    String employeesNumber = perfectBusinessManagement.getEmployeesNumber();
                    int integer = Integer.parseInt(employeesNumber);
                    employmentCount += integer;
                }

                String[] x = new String[]{"就业人数"};
                Integer[] y = new Integer[]{employmentCount};
                perfectBusinessManagementVoo.setX(x);
                perfectBusinessManagementVoo.setY(y);
            }

            return perfectBusinessManagementVoo;
        } else {
            return perfectBusinessManagementVoo;
        }
    }

    public ThreeWorkOpenCountVo threeWorkOpenList(String type) {
        Map<String, Integer> map = new HashMap<>();
        LambdaQueryWrapper<PerfectThreeWorkOpen> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PerfectThreeWorkOpen::getStatus, 0);
        List<PerfectThreeWorkOpen> perfectThreeWorkOpens = this.perfectThreeWorkOpenMapper.selectList(wrapper);
        ThreeWorkOpenCountVo threeWorkOpenCountVo = new ThreeWorkOpenCountVo();
        String[] x = new String[]{"党务", "政务", "财务"};
        Integer[] y = new Integer[]{0, 0, 0};
        if (null != perfectThreeWorkOpens && !perfectThreeWorkOpens.isEmpty()) {
            Integer i = 1;
            if ("type".equals(type)) {
                for (PerfectThreeWorkOpen perfectThreeWorkOpen : perfectThreeWorkOpens) {
                    String type1 = perfectThreeWorkOpen.getType();
                    if (map.isEmpty()) {
                        map.put(type1, i);
                    } else {
                        int j = 0;

                        for (Map.Entry<String, Integer> entry : map.entrySet()) {
                            String key = entry.getKey();
                            if (key.equals(type1)) {
                                Integer value = entry.getValue();
                                entry.setValue(value + 1);
                                j = 1;
                                break;
                            }
                        }

                        if (j == 0) {
                            map.put(type1, i);
                        }
                    }
                }
            }

            Integer a1 = map.get("0");
            if (a1 != null) {
                y[0] = a1;
            }

            Integer a2 = map.get("1");
            if (a2 != null) {
                y[1] = a2;
            }

            Integer a3 = map.get("2");
            if (a3 != null) {
                y[2] = a3;
            }

            threeWorkOpenCountVo.setX(x);
            threeWorkOpenCountVo.setY(y);
            return threeWorkOpenCountVo;
        } else {
            threeWorkOpenCountVo.setX(x);
            threeWorkOpenCountVo.setY(y);
            return threeWorkOpenCountVo;
        }
    }

    public RedAndYellowRollVoo redAndYellowRollList() {
        Map<String, Integer> map = new HashMap<>();
        LambdaQueryWrapper<PerfectRedAndYellowRoll> wrapper = new LambdaQueryWrapper<>();
        List<PerfectRedAndYellowRoll> perfectRedAndYellowRolls = this.perfectRedAndYellowRollMapper.selectList(wrapper);
        RedAndYellowRollVoo redAndYellowRollVoo = new RedAndYellowRollVoo();
        String[] x = new String[]{"红榜", "黄榜"};
        Integer[] y = new Integer[]{0, 0};
        Integer i = 1;
        if (null != perfectRedAndYellowRolls && !perfectRedAndYellowRolls.isEmpty()) {
            for (PerfectRedAndYellowRoll perfectRedAndYellowRoll : perfectRedAndYellowRolls) {
                Integer type = perfectRedAndYellowRoll.getType();
                if (map.isEmpty()) {
                    map.put(String.valueOf(type), i);
                } else {
                    int j = 0;

                    for (Map.Entry<String, Integer> entry : map.entrySet()) {
                        String key = entry.getKey();
                        if (key.equals(String.valueOf(type))) {
                            Integer value = entry.getValue();
                            entry.setValue(value + 1);
                            j = 1;
                            break;
                        }
                    }

                    if (j == 0) {
                        map.put(String.valueOf(type), i);
                    }
                }
            }

            Integer a1 = map.get("0");
            if (a1 != null) {
                y[0] = a1;
            }

            Integer a2 = map.get("1");
            if (a2 != null) {
                y[1] = a2;
            }

            redAndYellowRollVoo.setX(x);
            redAndYellowRollVoo.setY(y);
            return redAndYellowRollVoo;
        } else {
            redAndYellowRollVoo.setX(x);
            redAndYellowRollVoo.setY(y);
            return redAndYellowRollVoo;
        }
    }

    public TransformSocialTraditionsVoo transformSocialTraditionsList() {
        Map<String, Integer> map = new HashMap<>();
        LambdaQueryWrapper<PerfectTransformSocialTraditions> wrapper = new LambdaQueryWrapper<>();
        List<PerfectTransformSocialTraditions> perfectTransformSocialTraditionss = this.perfectTransformSocialTraditionsMapper.selectList(wrapper);
        TransformSocialTraditionsVoo transformSocialTraditionsVoo = new TransformSocialTraditionsVoo();
        Integer i = 1;
        if (null != perfectTransformSocialTraditionss && !perfectTransformSocialTraditionss.isEmpty()) {
            for (PerfectTransformSocialTraditions perfectTransformSocialTraditions : perfectTransformSocialTraditionss) {
                String title = perfectTransformSocialTraditions.getTitle();
                if (map.isEmpty()) {
                    map.put(title, i);
                } else {
                    int j = 0;

                    for (Map.Entry<String, Integer> entry : map.entrySet()) {
                        String key = entry.getKey();
                        if (key.equals(title)) {
                            Integer value = entry.getValue();
                            entry.setValue(value + 1);
                            j = 1;
                            break;
                        }
                    }

                    if (j == 0) {
                        map.put(title, i);
                    }
                }
            }

            int size = map.size();
            String[] x = new String[size];
            Integer[] y = new Integer[size];
            int a = 0;

            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                String key = entry.getKey();
                Integer value = entry.getValue();
                x[a] = key;
                y[a] = value;
                ++a;
            }

            transformSocialTraditionsVoo.setX(x);
            transformSocialTraditionsVoo.setY(y);
            return transformSocialTraditionsVoo;
        } else {
            return transformSocialTraditionsVoo;
        }
    }

    public LandscapingVo landscapingList(String type) {
        LambdaQueryWrapper<PerfectLandscaping> wrapper = new LambdaQueryWrapper<>();
        List<PerfectLandscaping> perfectLandscapings = this.perfectLandscapingMapper.selectList(wrapper);
        LandscapingVo landscapingVo = new LandscapingVo();
        Date now = new Date();
        int year = now.getYear() + 1900;
        int year1 = year - 1;
        if (null != perfectLandscapings && !perfectLandscapings.isEmpty()) {
            if ("year".equals(type)) {
                List<PerfectLandscaping> list = new ArrayList<>();

                for (PerfectLandscaping perfectLandscaping : perfectLandscapings) {
                    String time = perfectLandscaping.getTime();
                    if (year == Integer.parseInt(time)) {
                        list.add(perfectLandscaping);
                    } else if (year1 == Integer.parseInt(time)) {
                        list.add(perfectLandscaping);
                    }
                }

                String[] x = new String[list.size()];
                List<PerfectLandscapingVo> y = new ArrayList<>();

                for (int j = 0; j < list.size(); ++j) {
                    PerfectLandscaping perfectLandscaping = list.get(j);
                    String time = perfectLandscaping.getTime();
                    PerfectLandscapingVo perfectLandscapingVo = new PerfectLandscapingVo();
                    perfectLandscapingVo.setArea(perfectLandscaping.getArea());
                    perfectLandscapingVo.setCoverArea(perfectLandscaping.getCoverArea());
                    perfectLandscapingVo.setFractionOfCoverage(perfectLandscaping.getFractionOfCoverage());
                    perfectLandscapingVo.setGreeningRate(perfectLandscaping.getGreeningRate());
                    perfectLandscapingVo.setParkGreenArea(perfectLandscaping.getParkGreenArea());
                    perfectLandscapingVo.setPerCapita(perfectLandscaping.getPerCapita());
                    x[j] = time;
                    y.add(perfectLandscapingVo);
                }

                landscapingVo.setX(x);
                landscapingVo.setY(y);
            }
        } else {
            String[] x = new String[0];
            List<PerfectLandscapingVo> y = new ArrayList<>();
            landscapingVo.setX(x);
            landscapingVo.setY(y);
        }

        return landscapingVo;
    }

    public Integer perfectBacklogList() {
        LambdaQueryWrapper<PerfectBacklog> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PerfectBacklog::getStatus, 0);
        Integer integer = this.perfectBacklogMapper.selectCount(wrapper);
        return null == integer ? 0 : integer;
    }

    public ContradictionCountVo contradictionCountList() {
        Map<String, Integer> map = new HashMap<>();
        LambdaQueryWrapper<PerfectContradiction> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PerfectContradiction::getStatus, "0");
        List<PerfectContradiction> perfectContradictions = this.perfectContradictionMapper.selectList(wrapper);
        ContradictionCountVo contradictionCountVo = new ContradictionCountVo();
        if (null != perfectContradictions && !perfectContradictions.isEmpty()) {
            map.put("contradictionSummation", perfectContradictions.size());
            contradictionCountVo.setMap(map);
            Integer j = 1;
            List<Integer> year = year(perfectContradictions);
            int size1 = year.size();
            String[] x = new String[size1];
            List<ContradictionCountVoo> y = new ArrayList<>();

            for (int i = 0; i < year.size(); ++i) {
                Map<String, Integer> map1 = new HashMap<>();
                x[i] = String.valueOf(year.get(i));
                System.out.println(year.get(i));
                String dayAgoStartTime = getDayAgoStartTime(year.get(i), 1);
                String dayAgoEndTime = getDayAgoEndTime(year.get(i), 12);

                for (PerfectContradiction perfectContradiction : perfectContradictions.stream().filter((e) -> 0 <= e.getCreateTime().compareTo(dayAgoStartTime) && 0 >= e.getCreateTime().compareTo(dayAgoEndTime)).collect(Collectors.toList())) {
                    String reason = perfectContradiction.getReason();
                    if (map1.isEmpty()) {
                        map1.put(reason, j);
                    } else {
                        int h = 0;

                        for (Map.Entry<String, Integer> entry : map1.entrySet()) {
                            String key = entry.getKey();
                            if (key.equals(reason)) {
                                Integer value = entry.getValue();
                                entry.setValue(value + 1);
                                h = 1;
                                break;
                            }
                        }

                        if (h == 0) {
                            map1.put(reason, j);
                        }
                    }
                }

                ContradictionCountVoo contradictionCountVoo = new ContradictionCountVoo();
                int size = map1.size();
                String[] x1 = new String[size];
                Integer[] y1 = new Integer[size];
                int a = 0;

                for (Map.Entry<String, Integer> entry : map1.entrySet()) {
                    String key = entry.getKey();
                    Integer value = entry.getValue();
                    x1[a] = key;
                    y1[a] = value;
                    ++a;
                }

                contradictionCountVoo.setX(x1);
                contradictionCountVoo.setY(y1);
                y.add(contradictionCountVoo);
            }

            contradictionCountVo.setX(x);
            contradictionCountVo.setY(y);
            return contradictionCountVo;
        } else {
            map.put("contradictionSummation", 0);
            contradictionCountVo.setMap(map);
            return contradictionCountVo;
        }
    }

    public PerfectBuildingManagementVo buildingManagementList() {
        LambdaQueryWrapper<PerfectBuildingManagement> wrapper = new LambdaQueryWrapper<>();
        List<PerfectBuildingManagement> perfectBuildingManagements = this.perfectBuildingManagementMapper.selectList(wrapper);
        PerfectBuildingManagementVo perfectBuildingManagementVo = new PerfectBuildingManagementVo();
        String[] x = new String[3];
        BigDecimal[] y = new BigDecimal[3];
        if (null != perfectBuildingManagements && !perfectBuildingManagements.isEmpty()) {
            BigDecimal familyPopulationBig = new BigDecimal("0.00");
            BigDecimal registeredAreaBig = new BigDecimal("0.00");

            for (PerfectBuildingManagement perfectBuildingManagement : perfectBuildingManagements) {
                String familyPopulation = perfectBuildingManagement.getFamilyPopulation();
                if (!"0".equals(familyPopulation) && !"0.00".equals(familyPopulation)) {
                    String registeredArea = perfectBuildingManagement.getRegisteredArea();
                    if (!"0".equals(registeredArea) && !"0.00".equals(registeredArea)) {
                        BigDecimal str1 = new BigDecimal(familyPopulation);
                        BigDecimal str2 = new BigDecimal(registeredArea);
                        familyPopulationBig = familyPopulationBig.add(str1);
                        registeredAreaBig = registeredAreaBig.add(str2);
                    }
                }
            }

            x[0] = "住房总面积";
            y[0] = registeredAreaBig;
            x[1] = "住房总人口";
            y[1] = familyPopulationBig;
            x[2] = "人均面积";
            if (0 == familyPopulationBig.compareTo(new BigDecimal("0.00"))) {
                y[2] = registeredAreaBig;
            } else {
                y[2] = registeredAreaBig.divide(familyPopulationBig, 2, RoundingMode.HALF_UP);
            }

            perfectBuildingManagementVo.setX(x);
            perfectBuildingManagementVo.setY(y);
        } else {
            x[0] = "住房总面积";
            y[0] = new BigDecimal("0.00");
            x[1] = "住房总人口";
            y[1] = new BigDecimal("0.00");
            x[2] = "人均面积";
            y[2] = new BigDecimal("0.00");
            perfectBuildingManagementVo.setX(x);
            perfectBuildingManagementVo.setY(y);
        }

        return perfectBuildingManagementVo;
    }

    public PerfectMeetingVo meetingList() {
        LambdaQueryWrapper<PerfectMeeting> wrapper = new LambdaQueryWrapper<>();
        List<PerfectMeeting> perfectMeetingList = this.perfectMeetingMapper.selectList(wrapper);
        PerfectMeetingVo perfectMeetingVo = new PerfectMeetingVo();
        String[] x = new String[]{"总数", "支部党员大会", "党支部委员会", "党小组会", "党课"};
        Integer[] y = new Integer[]{0, 0, 0, 0, 0};
        Map<String, Integer> map = new HashMap<>();
        if (null != perfectMeetingList && !perfectMeetingList.isEmpty()) {
            for (PerfectMeeting perfectMeeting : perfectMeetingList) {
                String catalogue = perfectMeeting.getCatalogue();
                if (map.isEmpty()) {
                    map.put(catalogue, 1);
                } else if (map.containsKey(catalogue)) {
                    Integer integer = map.get(catalogue);
                    map.put(catalogue, integer + 1);
                } else {
                    map.put(catalogue, 1);
                }
            }

            int size = perfectMeetingList.size();
            y[0] = size;
            Integer integer1 = map.get("支部党员大会");
            if (null != integer1) {
                y[1] = integer1;
            }

            Integer integer2 = map.get("党支部委员会");
            if (null != integer2) {
                y[2] = integer2;
            }

            Integer integer3 = map.get("党小组会");
            if (null != integer3) {
                y[3] = integer3;
            }

            Integer integer4 = map.get("党课");
            if (null != integer4) {
                y[4] = integer4;
            }

            perfectMeetingVo.setX(x);
            perfectMeetingVo.setY(y);
        } else {
            perfectMeetingVo.setX(x);
            perfectMeetingVo.setY(y);
        }

        return perfectMeetingVo;
    }

    public PerfectPropertyManagementVo propertyManagementList() {
        LambdaQueryWrapper<PerfectPropertyManagement> wrapper = new LambdaQueryWrapper<>();
        List<PerfectPropertyManagement> perfectBuildingManagements = this.perfectPropertyManagementMapper.selectList(wrapper);
        PerfectPropertyManagementVo perfectPropertyManagementVo = new PerfectPropertyManagementVo();
        Map<String, Integer> map = new HashMap<>();
        if (null != perfectBuildingManagements || !perfectBuildingManagements.isEmpty()) {
            for (PerfectPropertyManagement perfectPropertyManagement : perfectBuildingManagements) {
                String propertyType = perfectPropertyManagement.getPropertyType();
                if (map.isEmpty()) {
                    map.put(propertyType, 1);
                } else if (map.containsKey(propertyType)) {
                    map.compute(propertyType, (k, integer) -> integer + 1);
                } else {
                    map.put(propertyType, 1);
                }
            }

            int size = map.size();
            String[] x = new String[size];
            Integer[] y = new Integer[size];
            int j = 0;

            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                x[j] = entry.getKey();
                y[j] = entry.getValue();
                ++j;
            }

            perfectPropertyManagementVo.setX(x);
            perfectPropertyManagementVo.setY(y);
        }

        return perfectPropertyManagementVo;
    }

    public RuralGovernmentVo ruralGovernmentList() {
        RuralGovernmentVo ruralGovernmentVo = new RuralGovernmentVo();
        String[] x = new String[]{"乡村治理", "民政救济", "工作内容", "三零创建", "移风易俗"};
        Integer[] y = new Integer[]{0, 0, 0, 0, 0};
        int integer = 0;
        LambdaQueryWrapper<PerfectRelief> wrapper1 = new LambdaQueryWrapper<>();
        Integer integer1 = this.perfectReliefMapper.selectCount(wrapper1);
        if (null != integer1) {
            y[1] = integer1;
            integer = integer + integer1;
        }

        LambdaQueryWrapper<PerfectWork> wrapper2 = new LambdaQueryWrapper<>();
        Integer integer2 = this.perfectWorkMapper.selectCount(wrapper2);
        if (null != integer2) {
            y[2] = integer2;
            integer = integer + integer2;
        }

        LambdaQueryWrapper<PerfectCreateThreeZeros> wrapper3 = new LambdaQueryWrapper<>();
        wrapper3.eq(PerfectCreateThreeZeros::getStatus, 0);
        Integer integer3 = this.perfectCreateThreeZerosMapper.selectCount(wrapper3);
        if (null != integer3) {
            y[3] = integer3;
            integer = integer + integer3;
        }

        LambdaQueryWrapper<PerfectTransformSocialTraditions> wrapper4 = new LambdaQueryWrapper<>();
        Integer integer4 = this.perfectTransformSocialTraditionsMapper.selectCount(wrapper4);
        if (null != integer4) {
            y[4] = integer4;
            integer = integer + integer4;
        }

        y[0] = integer;
        ruralGovernmentVo.setX(x);
        ruralGovernmentVo.setY(y);
        return ruralGovernmentVo;
    }

    public Integer perfectConvenienceList() {
        LambdaQueryWrapper<PerfectConvenience> wrapper1 = new LambdaQueryWrapper<>();
        Integer integer = this.perfectConvenienceMapper.selectCount(wrapper1);
        if (null == integer) {
            integer = 0;
        }

        return integer;
    }

    public String drawing() {
        LambdaQueryWrapper<PerfectOperate> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PerfectOperate::getType, "chart");
        PerfectOperate perfectOperate = this.perfectOperateMapper.selectOne(wrapper);
        String file = "";
        if (null != perfectOperate) {
            file = perfectOperate.getFile();
            if (null != file && !file.isEmpty()) {
                try {
                    file = this.minioUtil.getObjectUrl(this.bucketName, file);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            } else {
                file = "";
            }
        }

        return file;
    }

    public List<PerfectContradiction> year1(String year) {
        String dayAgoStartTime = getDayAgoStartTime(Integer.parseInt(year), 1);
        String dayAgoEndTime = getDayAgoEndTime(Integer.parseInt(year), 12);
        LambdaQueryWrapper<PerfectContradiction> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PerfectContradiction::getStatus, "0")
                .ge(PerfectContradiction::getCreateTime, dayAgoStartTime)
                .le(PerfectContradiction::getCreateTime, dayAgoEndTime);
        return this.perfectContradictionMapper.selectList(wrapper);
    }

    public static List<Integer> year(List<PerfectContradiction> list) {
        List<Integer> list1 = new ArrayList<>();

        for (PerfectContradiction perfectContradiction : list) {
            String createTime = perfectContradiction.getCreateTime();
            String substring = createTime.substring(0, 4);
            int i = Integer.parseInt(substring);
            list1.add(i);
        }

        return list1.stream().distinct().collect(Collectors.toList());
    }

    public static int getAge(String birthday) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date parse = sdf.parse(birthday);
        Calendar instance = Calendar.getInstance();
        if (instance.before(parse)) {
            return 0;
        } else {
            int year = instance.get(1);
            int month = instance.get(2);
            int day = instance.get(5);
            instance.setTime(parse);
            int year1 = instance.get(1);
            int month1 = instance.get(2);
            int day1 = instance.get(5);
            int age = year - year1;
            if (month <= month1) {
                if (month == month1) {
                    if (day < day1) {
                        --age;
                    }
                } else {
                    --age;
                }
            }

            return age;
        }
    }

    public static String getDayAgoStartTime(int year, int month) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date daysAgoTime = getBeginTime(year, month);
        String str = sdf.format(daysAgoTime);
        return str + " 00:00:00";
    }

    public static String getDayAgoEndTime(int year, int month) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date daysAgoTime = getEndTime(year, month);
        String str = sdf.format(daysAgoTime);
        return str + " 23:59:59";
    }

    public static Date getBeginTime(int year, int month) {
        YearMonth yearMonth = YearMonth.of(year, month);
        LocalDate localDate = yearMonth.atDay(1);
        LocalDateTime startOfDay = localDate.atStartOfDay();
        ZonedDateTime zonedDateTime = startOfDay.atZone(ZoneId.of("Asia/Shanghai"));
        return Date.from(zonedDateTime.toInstant());
    }

    public static Date getEndTime(int year, int month) {
        YearMonth yearMonth = YearMonth.of(year, month);
        LocalDate endOfMonth = yearMonth.atEndOfMonth();
        LocalDateTime localDateTime = endOfMonth.atTime(23, 59, 59, 999);
        ZonedDateTime zonedDateTime = localDateTime.atZone(ZoneId.of("Asia/Shanghai"));
        return Date.from(zonedDateTime.toInstant());
    }
}
