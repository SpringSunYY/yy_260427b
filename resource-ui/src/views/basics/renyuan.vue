<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="关键词" prop="keyWord">
        <el-input
          v-model="queryParams.keyWord"
          placeholder="请输入关键词"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
        >新增
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
      <el-col :span="1.5">
        <el-button
          type="info"
          plain
          icon="el-icon-upload2"
          size="mini"
          @click="handleImport"
        >导入</el-button>
      </el-col>
    </el-row>

    <el-table v-loading="loading" :data="renyuanList" @selection-change="handleSelectionChange">
      <el-table-column label="姓名" align="center" prop="name"/>
      <el-table-column label="性别" align="center" prop="sex">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.party_gender" :value="scope.row.sex"/>
        </template>
      </el-table-column>
      <el-table-column label="身份证" align="center" prop="idCard"/>
      <el-table-column label="出生日期" align="center" prop="birthday" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.birthday, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="婚姻状态" align="center" prop="maritalStatus">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.rural_marriage" :value="scope.row.maritalStatus"/>
        </template>
      </el-table-column>
      <el-table-column label="户口性质" align="center" prop="registerType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.rural_residence" :value="scope.row.registerType"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
          >删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改人员信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="1200px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="110px">
        <!-- 第一行：姓名 + 性别 + 民族 -->
        <el-row :gutter="10">
          <el-col :span="8">
            <el-form-item label="姓名" prop="name">
              <el-input v-model="form.name" placeholder="请输入姓名"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="性别" prop="sex">
              <el-select v-model="form.sex" placeholder="请选择性别">
                <el-option
                  v-for="dict in dict.type.party_gender"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="民族" prop="nation">
              <el-select v-model="form.nation" placeholder="请选择民族">
                <el-option
                  v-for="dict in dict.type.rural_nation"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第二行：国籍 + 身份证 + 出生日期 -->
        <el-row :gutter="10">
          <el-col :span="8">
            <el-form-item label="国籍" prop="nationality">
              <el-select v-model="form.nationality" placeholder="请选择国籍">
                <el-option
                  v-for="dict in dict.type.rural_nationality"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="身份证" prop="idCard">
              <el-input v-model="form.idCard" placeholder="请输入身份证"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="出生日期" prop="birthday">
              <el-date-picker clearable
                              v-model="form.birthday"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择出生日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第三行：文化程度 + 婚姻状态 + 户主关系 -->
        <el-row :gutter="10">
          <el-col :span="8">
            <el-form-item label="文化程度" prop="standardOfCulture">
              <el-select v-model="form.standardOfCulture" placeholder="请选择文化程度">
                <el-option
                  v-for="dict in dict.type.rural_education"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="婚姻状态" prop="maritalStatus">
              <el-select v-model="form.maritalStatus" placeholder="请选择婚姻状态">
                <el-option
                  v-for="dict in dict.type.rural_marriage"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="户主关系" prop="householdRelationship">
              <el-select v-model="form.householdRelationship" placeholder="请选择户主关系">
                <el-option
                  v-for="dict in dict.type.rural_relationship"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第四行：户口性质 + 户籍地 + 现居地 -->
        <el-row :gutter="10">
          <el-col :span="8">
            <el-form-item label="户口性质" prop="registerType">
              <el-select v-model="form.registerType" placeholder="请选择户口性质">
                <el-option
                  v-for="dict in dict.type.rural_residence"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="户籍地" prop="placeOfDomicile">
              <el-input v-model="form.placeOfDomicile" placeholder="请输入户籍地"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="现居地" prop="presentAddress">
              <el-input v-model="form.presentAddress" placeholder="请输入现居地"/>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第五行：联系电话 + 职业 + 备注 -->
        <el-row :gutter="10">
          <el-col :span="8">
            <el-form-item label="联系电话" prop="tel">
              <el-input v-model="form.tel" placeholder="请输入联系电话"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="职业" prop="occupation">
              <el-select v-model="form.occupation" placeholder="请选择职业">
                <el-option
                  v-for="dict in dict.type.rural_occupation"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" placeholder="请输入备注"/>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第六行：父亲 + 父亲身份证 + 母亲 -->
        <el-row :gutter="10">
          <el-col :span="8">
            <el-form-item label="父亲" prop="father">
              <el-select
                v-model="form.father"
                filterable
                remote
                reserve-keyword
                placeholder="请输入关键词搜索"
                :remote-method="(q) => searchPerson(q, 'father')"
                :loading="searchLoading"
                @focus="searchPerson('', 'father')"
                @change="(val) => fillIdCard(val, 'father')"
              >
                <el-option
                  v-for="item in fatherOptions"
                  :key="item.id"
                  :label="`${item.name}  ${item.idCard || ''}`"
                  :value="item.name"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="父亲身份证号码" prop="fatherIdCard">
              <el-input v-model="form.fatherIdCard" placeholder="请输入父亲身份证号码"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="母亲" prop="mather">
              <el-select
                v-model="form.mather"
                filterable
                remote
                reserve-keyword
                placeholder="请输入关键词搜索"
                :remote-method="(q) => searchPerson(q, 'mather')"
                :loading="searchLoading"
                @focus="searchPerson('', 'mather')"
                @change="(val) => fillIdCard(val, 'mather')"
              >
                <el-option
                  v-for="item in matherOptions"
                  :key="item.id"
                  :label="`${item.name}  ${item.idCard || ''}`"
                  :value="item.name"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第七行：母亲身份证 + 配偶 + 配偶身份证 -->
        <el-row :gutter="10">
          <el-col :span="8">
            <el-form-item label="母亲身份证号码" prop="matherIdCard">
              <el-input v-model="form.matherIdCard" placeholder="请输入母亲身份证号码"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="配偶" prop="mate">
              <el-select
                v-model="form.mate"
                filterable
                remote
                reserve-keyword
                placeholder="请输入关键词搜索"
                :remote-method="(q) => searchPerson(q, 'mate')"
                :loading="searchLoading"
                @focus="searchPerson('', 'mate')"
                @change="(val) => fillIdCard(val, 'mate')"
              >
                <el-option
                  v-for="item in mateOptions"
                  :key="item.id"
                  :label="`${item.name}  ${item.idCard || ''}`"
                  :value="item.name"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="配偶身份证号码" prop="mateIdCard">
              <el-input v-model="form.mateIdCard" placeholder="请输入配偶身份证号码"/>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第八行：迁出 + 迁出事由 + 迁出日期 -->
        <el-row :gutter="10">
          <el-col :span="8">
            <el-form-item label="迁出" prop="emigration">
              <el-select v-model="form.emigration" placeholder="请选择迁出">
                <el-option
                  v-for="dict in dict.type.is_yes_no"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8" v-if="form.emigration === '0'">
            <el-form-item label="迁出事由" prop="emigrationCause">
              <el-select v-model="form.emigrationCause" placeholder="请选择迁出事由">
                <el-option
                  v-for="dict in dict.type.reasons_relocation"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8" v-if="form.emigration === '0'">
            <el-form-item label="迁出日期" prop="emigrationTime">
              <el-date-picker clearable
                              v-model="form.emigrationTime"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择迁出日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第九行：死亡 + 死亡日期 -->
        <el-row :gutter="10">
          <el-col :span="8">
            <el-form-item label="死亡" prop="die">
              <el-select v-model="form.die" placeholder="请选择死亡">
                <el-option
                  v-for="dict in dict.type.is_yes_no"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8" v-if="form.die === '1'">
            <el-form-item label="死亡日期" prop="dieTime">
              <el-date-picker clearable
                              v-model="form.dieTime"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择死亡日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 人员导入对话框 -->
    <el-dialog :title="upload.title" :visible.sync="upload.open" width="400px" append-to-body>
      <el-upload
        ref="upload"
        :limit="1"
        accept=".xlsx, .xls"
        :disabled="upload.isUploading"
        :auto-upload="false"
        drag
      >
        <i class="el-icon-upload"></i>
        <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
        <div class="el-upload__tip text-center" slot="tip">
          <span>仅允许导入xls、xlsx格式文件。</span>
          <el-link type="primary" :underline="false" style="font-size:12px;vertical-align: baseline;" @click="importTemplate">下载模板</el-link>
        </div>
      </el-upload>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitFileForm">确 定</el-button>
        <el-button @click="upload.open = false">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {addRenyuan, delRenyuan, getRenyuan, listRenyuan, updateRenyuan} from "@/api/basics/renyuan";
import {getToken} from "@/utils/auth";
import axios from "axios";

export default {
  name: "Renyuan",
  dicts: ['is_yes_no', 'rural_nation', 'rural_nationality', 'rural_education', 'rural_relationship', 'rural_marriage', 'rural_residence', 'party_gender', 'reasons_relocation', 'rural_occupation'],
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 人员信息表格数据
      renyuanList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        keyWord: null,
        name: null,
        sex: null,
        nation: null,
        nationality: null,
        idCard: null,
        birthday: null,
        standardOfCulture: null,
        maritalStatus: null,
        father: null,
        fatherIdCard: null,
        mather: null,
        matherIdCard: null,
        householdRelationship: null,
        registerType: null,
        placeOfDomicile: null,
        presentAddress: null,
        tel: null,
        occupation: null,
        mate: null,
        mateIdCard: null,
        emigration: null,
        emigrationCause: null,
        emigrationTime: null,
        die: null,
        dieTime: null
      },
      // 搜索下拉框加载状态
      searchLoading: false,
      // 父亲/母亲/配偶 下拉选项
      fatherOptions: [],
      matherOptions: [],
      mateOptions: [],
      // 当前搜索关键词缓存（用于 change 后回填）
      fatherCache: {},
      matherCache: {},
      mateCache: {},
      // 表单参数
      form: {},
      // 导入参数
      upload: {
        open: false,
        title: "",
        isUploading: false
      },
      // 表单校验
      rules: {
        name: [
          {required: true, message: "姓名不能为空", trigger: "blur"}
        ],
        sex: [
          {required: true, message: "性别不能为空", trigger: "change"}
        ],
        nation: [
          {required: true, message: "民族不能为空", trigger: "change"}
        ],
        nationality: [
          {required: true, message: "国籍不能为空", trigger: "change"}
        ],
        idCard: [
          {required: true, message: "身份证不能为空", trigger: "blur"}
        ],
        birthday: [
          {required: true, message: "出生日期不能为空", trigger: "blur"}
        ],
        standardOfCulture: [
          {required: true, message: "文化程度不能为空", trigger: "change"}
        ],
        maritalStatus: [
          {required: true, message: "婚姻状态不能为空", trigger: "change"}
        ],
        emigration: [
          {required: true, message: "迁出不能为空", trigger: "change"}
        ],
        emigrationCause: [
          {required: true, message: "迁出事由不能为空", trigger: "change"}
        ],
        emigrationTime: [
          {required: true, message: "迁出日期不能为空", trigger: "blur"}
        ],
        die: [
          {required: true, message: "死亡不能为空", trigger: "change"}
        ],
        dieTime: [
          {required: true, message: "死亡日期不能为空", trigger: "blur"}
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询人员信息列表 */
    getList() {
      this.loading = true;
      listRenyuan(this.queryParams).then(response => {
        this.renyuanList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        name: null,
        sex: null,
        nation: null,
        nationality: null,
        idCard: null,
        birthday: null,
        standardOfCulture: null,
        maritalStatus: null,
        father: null,
        fatherIdCard: null,
        mather: null,
        matherIdCard: null,
        householdRelationship: null,
        registerType: null,
        placeOfDomicile: null,
        presentAddress: null,
        tel: null,
        occupation: null,
        mate: null,
        mateIdCard: null,
        remark: null,
        emigration: null,
        emigrationCause: null,
        emigrationTime: null,
        die: null,
        dieTime: null
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.clearSearchOptions();
      this.open = true;
      this.title = "添加人员信息";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      this.clearSearchOptions();
      const id = row.id || this.ids
      getRenyuan(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改人员信息";
      });
    },
    /** 清空搜索下拉相关状态 */
    clearSearchOptions() {
      this.fatherOptions = [];
      this.matherOptions = [];
      this.mateOptions = [];
      this.fatherCache = {};
      this.matherCache = {};
      this.mateCache = {};
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateRenyuan(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addRenyuan(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除人员信息编号为"' + ids + '"的数据项？').then(function () {
        return delRenyuan(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 搜索人员（父亲/母亲/配偶下拉框远程搜索） */
    searchPerson(query, type) {
      this.searchLoading = true;
      listRenyuan({keyWord: query || '', pageNum: 1, pageSize: 50}).then(response => {
        const list = response.rows || [];
        if (type === 'father') {
          this.fatherOptions = list;
          this.fatherCache = {};
          list.forEach(item => {
            this.fatherCache[item.name] = item.idCard;
          });
        } else if (type === 'mather') {
          this.matherOptions = list;
          this.matherCache = {};
          list.forEach(item => {
            this.matherCache[item.name] = item.idCard;
          });
        } else if (type === 'mate') {
          this.mateOptions = list;
          this.mateCache = {};
          list.forEach(item => {
            this.mateCache[item.name] = item.idCard;
          });
        }
        this.searchLoading = false;
      });
    },
    /** 选中父亲/母亲/配偶后自动填充身份证 */
    fillIdCard(name, type) {
      if (!name) return;
      if (type === 'father') {
        this.form.fatherIdCard = this.fatherCache[name] || null;
      } else if (type === 'mather') {
        this.form.matherIdCard = this.matherCache[name] || null;
      } else if (type === 'mate') {
        this.form.mateIdCard = this.mateCache[name] || null;
      }
    },
    /** 导入按钮操作 */
    handleImport() {
      this.upload.title = "人员导入";
      this.upload.open = true;
    },
    /** 下载模板操作 */
    importTemplate() {
      const baseUrl = process.env.VUE_APP_BASE_API;
      const url = baseUrl + '/importOrExport';
      const xhr = new XMLHttpRequest();
      xhr.open('GET', url, true);
      xhr.setRequestHeader('Authorization', 'Bearer ' + getToken());
      xhr.setRequestHeader('type', '4');
      xhr.responseType = 'blob';
      xhr.onload = function() {
        if (this.status === 200) {
          const blob = this.response;
          const link = document.createElement('a');
          link.href = window.URL.createObjectURL(blob);
          link.download = `人员信息导入模版${new Date().getTime()}.xlsx`;
          document.body.appendChild(link);
          link.click();
          document.body.removeChild(link);
          window.URL.revokeObjectURL(link.href);
        }
      };
      xhr.send();
    },
    // 提交上传文件
    submitFileForm() {
      const uploadFile = this.$refs.upload.uploadFiles;
      if (!uploadFile || uploadFile.length === 0) {
        this.$modal.msgWarning("请选择要上传的文件");
        return;
      }
      const file = uploadFile[0].raw;
      const formData = new FormData();
      formData.append("file", file);
      this.upload.isUploading = true;
      axios.post(process.env.VUE_APP_BASE_API + "/importOrExport", formData, {
        headers: {
          "Authorization": "Bearer " + getToken(),
          "type": "4"
        }
      }).then(res => {
        this.upload.open = false;
        this.upload.isUploading = false;
        this.$refs.upload.clearFiles();
        this.$alert("<div style='overflow: auto;overflow-x: hidden;max-height: 70vh;padding: 10px 20px 0;'>" + res.data.msg + "</div>", "导入结果", {dangerouslyUseHTMLString: true});
        this.getList();
      }).catch(() => {
        this.upload.isUploading = false;
        this.$refs.upload.clearFiles();
      });
    }
  }
};
</script>
