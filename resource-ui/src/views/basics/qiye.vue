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
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"/>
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


    <el-table v-loading="loading" :data="qiyeList" @selection-change="handleSelectionChange">
      <el-table-column label="企业名称" align="center" prop="name"/>
      <el-table-column label="法定代表人" align="center" prop="legalRepresentative"/>
      <el-table-column label="注册资本" align="center" prop="registeredCapital"/>
      <el-table-column label="企业类型" align="center" prop="typeOfEnterprise">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.enterprise_type" :value="scope.row.typeOfEnterprise"/>
        </template>
      </el-table-column>
      <el-table-column label="经营状态" align="center" prop="manageType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.business_status" :value="scope.row.manageType"/>
        </template>
      </el-table-column>
      <el-table-column label="成立日期" align="center" prop="establishTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.establishTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="从业人数" align="center" prop="employeesNumber"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['system:qiye:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['system:qiye:remove']"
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

    <!-- 添加或修改企业信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80%" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="140px">
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="企业名称" prop="name">
              <el-input v-model="form.name" placeholder="请输入企业名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="统一社会信用代码" prop="unifiedSocialCreditCode">
              <el-input v-model="form.unifiedSocialCreditCode" placeholder="请输入统一社会信用代码"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="法定代表人" prop="legalRepresentative">
              <el-input v-model="form.legalRepresentative" placeholder="请输入法定代表人"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="经营状态" prop="manageType">
              <el-select v-model="form.manageType" placeholder="请选择经营状态">
                <el-option
                  v-for="dict in dict.type.business_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="成立日期" prop="establishTime">
              <el-date-picker clearable
                              v-model="form.establishTime"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择成立日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="行政区划" prop="administrativeDivision">
              <el-input v-model="form.administrativeDivision" placeholder="请输入行政区划"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="注册资本" prop="registeredCapital">
              <el-input v-model="form.registeredCapital" placeholder="请输入注册资本"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="实缴资本" prop="contributedCapital">
              <el-input v-model="form.contributedCapital" placeholder="请输入实缴资本"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="企业类型" prop="typeOfEnterprise">
              <el-select v-model="form.typeOfEnterprise" placeholder="请选择企业类型">
                <el-option
                  v-for="dict in dict.type.enterprise_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="所属行业" prop="industryInvolved">
              <el-select v-model="form.industryInvolved" placeholder="请选择所属行业">
                <el-option
                  v-for="dict in dict.type.industry_sector"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="工商注册号" prop="businessRegistrationNumber">
              <el-input v-model="form.businessRegistrationNumber" placeholder="请输入工商注册号"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="组织机构代码" prop="organizingInstitutionBarCode">
              <el-input v-model="form.organizingInstitutionBarCode" placeholder="请输入组织机构代码"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="纳税人识别号" prop="taxpayerNumber">
              <el-input v-model="form.taxpayerNumber" placeholder="请输入纳税人识别号"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="纳税人资质" prop="taxpayerCertification">
              <el-select v-model="form.taxpayerCertification" placeholder="请选择纳税人资质">
                <el-option
                  v-for="dict in dict.type.taxpayer_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="营业期限" prop="businessTerm">
              <el-input v-model="form.businessTerm" placeholder="请输入营业期限"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="核准日期" prop="examineTime">
              <el-date-picker clearable
                              v-model="form.examineTime"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择核准日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="登记机关" prop="registrationAuthority">
              <el-input v-model="form.registrationAuthority" placeholder="请输入登记机关"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="从业人数" prop="employeesNumber">
              <el-input v-model="form.employeesNumber" placeholder="请输入从业人数"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="曾用名" prop="lastName">
              <el-input v-model="form.lastName" placeholder="请输入曾用名"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="注册地址" prop="registerAddress">
              <el-input v-model="form.registerAddress" placeholder="请输入注册地址"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="经营范围" prop="businessScope">
              <el-input v-model="form.businessScope" type="textarea" :rows="3" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="企业介绍" prop="businessIntroduce">
              <el-input v-model="form.businessIntroduce" type="textarea" :rows="3" placeholder="请输入企业介绍"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 企业导入对话框 -->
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
import {addQiye, delQiye, getQiye, listQiye, updateQiye} from "@/api/basics/qiye";
import {getToken} from "@/utils/auth";
import axios from "axios";

export default {
  name: "Qiye",
  dicts: ['business_status', 'taxpayer_type', 'industry_sector', 'enterprise_type'],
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
      // 企业信息表格数据
      qiyeList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        name: null,
        unifiedSocialCreditCode: null,
        legalRepresentative: null,
        manageType: null,
        establishTime: null,
        administrativeDivision: null,
        registeredCapital: null,
        contributedCapital: null,
        typeOfEnterprise: null,
        industryInvolved: null,
        businessRegistrationNumber: null,
        organizingInstitutionBarCode: null,
        taxpayerNumber: null,
        taxpayerCertification: null,
        businessTerm: null,
        examineTime: null,
        registrationAuthority: null,
        employeesNumber: null,
        lastName: null,
        registerAddress: null,
        businessScope: null,
        businessIntroduce: null,
      },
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
          {required: true, message: "企业名称不能为空", trigger: "blur"}
        ],
        unifiedSocialCreditCode: [
          {required: true, message: "统一社会信用代码不能为空", trigger: "blur"}
        ],
        legalRepresentative: [
          {required: true, message: "法定代表人不能为空", trigger: "blur"}
        ],
        manageType: [
          {required: true, message: "经营状态不能为空", trigger: "change"}
        ],
        establishTime: [
          {required: true, message: "成立日期不能为空", trigger: "blur"}
        ],
        administrativeDivision: [
          {required: true, message: "行政区划不能为空", trigger: "blur"}
        ],
        registeredCapital: [
          {required: true, message: "注册资本不能为空", trigger: "blur"}
        ],
        contributedCapital: [
          {required: true, message: "实缴资本不能为空", trigger: "blur"}
        ],
        typeOfEnterprise: [
          {required: true, message: "企业类型不能为空", trigger: "change"}
        ],
        industryInvolved: [
          {required: true, message: "所属行业不能为空", trigger: "change"}
        ],
        businessRegistrationNumber: [
          {required: true, message: "工商注册号不能为空", trigger: "blur"}
        ],
        organizingInstitutionBarCode: [
          {required: true, message: "组织机构代码不能为空", trigger: "blur"}
        ],
        taxpayerNumber: [
          {required: true, message: "纳税人识别号不能为空", trigger: "blur"}
        ],
        taxpayerCertification: [
          {required: true, message: "纳税人资质不能为空", trigger: "change"}
        ],
        businessTerm: [
          {required: true, message: "营业期限不能为空", trigger: "blur"}
        ],
        examineTime: [
          {required: true, message: "核准日期不能为空", trigger: "blur"}
        ],
        registrationAuthority: [
          {required: true, message: "登记机关不能为空", trigger: "blur"}
        ],
        employeesNumber: [
          {required: true, message: "从业人数不能为空", trigger: "blur"}
        ],
        lastName: [
          {required: true, message: "曾用名不能为空", trigger: "blur"}
        ],
        registerAddress: [
          {required: true, message: "注册地址不能为空", trigger: "blur"}
        ],
        businessScope: [
          {required: true, message: "经营范围不能为空", trigger: "blur"}
        ],
        businessIntroduce: [
          {required: true, message: "企业介绍不能为空", trigger: "blur"}
        ],
        remark: [
          {required: true, message: "备注不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询企业信息列表 */
    getList() {
      this.loading = true;
      listQiye(this.queryParams).then(response => {
        this.qiyeList = response.rows;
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
        unifiedSocialCreditCode: null,
        legalRepresentative: null,
        manageType: null,
        establishTime: null,
        administrativeDivision: null,
        registeredCapital: null,
        contributedCapital: null,
        typeOfEnterprise: null,
        industryInvolved: null,
        businessRegistrationNumber: null,
        organizingInstitutionBarCode: null,
        taxpayerNumber: null,
        taxpayerCertification: null,
        businessTerm: null,
        examineTime: null,
        registrationAuthority: null,
        employeesNumber: null,
        lastName: null,
        registerAddress: null,
        businessScope: null,
        businessIntroduce: null,
        remark: null,
        createTime: null,
        updateTime: null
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
      this.open = true;
      this.title = "添加企业信息";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getQiye(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改企业信息";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateQiye(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addQiye(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除企业信息编号为"' + ids + '"的数据项？').then(function () {
        return delQiye(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导入按钮操作 */
    handleImport() {
      this.upload.title = "企业导入";
      this.upload.open = true;
    },
    /** 下载模板操作 */
    importTemplate() {
      const baseUrl = process.env.VUE_APP_BASE_API;
      const url = baseUrl + '/importOrExport';
      const xhr = new XMLHttpRequest();
      xhr.open('GET', url, true);
      xhr.setRequestHeader('Authorization', 'Bearer ' + getToken());
      xhr.setRequestHeader('type', '3');
      xhr.responseType = 'blob';
      xhr.onload = function() {
        if (this.status === 200) {
          const blob = this.response;
          const link = document.createElement('a');
          link.href = window.URL.createObjectURL(blob);
          link.download = `企业信息导入模版${new Date().getTime()}.xlsx`;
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
          "type": "3"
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
