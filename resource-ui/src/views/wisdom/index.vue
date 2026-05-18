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

    <el-table v-loading="loading" :data="wisdomList" @selection-change="handleSelectionChange">
      <el-table-column label="党员姓名" align="center" prop="name"/>
      <el-table-column label="性别" align="center" prop="gender">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.party_gender" :value="scope.row.gender"/>
        </template>
      </el-table-column>
      <el-table-column label="人员类别" align="center" prop="category">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.user_type" :value="scope.row.category"/>
        </template>
      </el-table-column>
      <el-table-column label="职务" align="center" prop="post">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.user_position" :value="scope.row.post"/>
        </template>
      </el-table-column>
      <el-table-column label="申请入党时间" align="center" prop="applyJoinDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.applyJoinDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="入党时间" align="center" prop="joinDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.joinDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            @click="handleView(scope.row)"
          >查看
          </el-button>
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

    <!-- 添加或修改党员基本信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="600px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-divider content-position="left">基本信息</el-divider>
        <el-form-item label="党员姓名" prop="name">
          <el-input v-model="form.name" placeholder="请输入党员姓名" :readonly="isView"/>
        </el-form-item>
        <el-form-item label="手机号" prop="phone">
          <el-input v-model="form.phone" placeholder="请输入手机号" :readonly="isView"/>
        </el-form-item>
        <el-form-item label="身份证号" prop="cardId">
          <el-input v-model="form.cardId" placeholder="请输入身份证号" :readonly="isView"/>
        </el-form-item>
        <el-form-item label="性别" prop="gender">
          <el-select v-model="form.gender" placeholder="请选择性别" :disabled="isView">
            <el-option
              v-for="dict in dict.type.party_gender"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="民族" prop="race">
          <el-select v-model="form.race" placeholder="请选择民族" :disabled="isView">
            <el-option
              v-for="dict in dict.type.rural_nation"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="家庭地址" prop="address">
          <el-input v-model="form.address" placeholder="请输入家庭地址" :readonly="isView"/>
        </el-form-item>
        <el-form-item label="出身日期" prop="birthTime">
          <el-date-picker clearable
                          v-model="form.birthTime"
                          type="date"
                          value-format="yyyy-MM-dd"
                          :disabled="isView"
                          placeholder="请选择出身日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="学历" prop="education">
          <el-select v-model="form.education" placeholder="请选择学历" :disabled="isView">
            <el-option
              v-for="dict in dict.type.rural_education"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="籍贯" prop="nationality">
          <el-input v-model="form.nationality" placeholder="请输入籍贯" :readonly="isView"/>
        </el-form-item>
        <el-form-item label="是否台湾籍">
          <el-radio-group v-model="form.nativeState" :disabled="isView">
            <el-radio
              v-for="dict in dict.type.is_yes_no"
              :key="dict.value"
              :label="dict.value"
            >{{ dict.label }}
            </el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="工作岗位" prop="position">
          <el-select v-model="form.position" placeholder="请选择工作岗位" :disabled="isView">
            <el-option
              v-for="dict in dict.type.work_position"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="是否退休">
          <el-radio-group v-model="form.retireState" :disabled="isView">
            <el-radio
              v-for="dict in dict.type.is_yes_no"
              :key="dict.value"
              :label="dict.value"
            >{{ dict.label }}
            </el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="党员状态" prop="userState">
          <el-select v-model="form.userState" placeholder="请选择党员状态">
            <el-option
              v-for="dict in dict.type.user_state"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="党员照片">
          <MinIoFileUpload v-model="form" :form-data="form" photo-field="photoUrl" file-field="filePath"
                           :readonly="isView"/>
        </el-form-item>
        <el-divider content-position="left">党员信息</el-divider>
        <el-form-item label="所属组织" prop="organization">
          <el-input v-model="form.organization" placeholder="请输入所属组织" :readonly="isView"/>
        </el-form-item>
        <el-form-item label="职务" prop="post">
          <el-select v-model="form.post" placeholder="请选择职务" :disabled="isView">
            <el-option
              v-for="dict in dict.type.user_position"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="人员类别" prop="category">
          <el-select v-model="form.category" placeholder="请选择人员类别" :disabled="isView">
            <el-option
              v-for="dict in dict.type.user_type"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="申请入党时间" prop="applyJoinDate">
          <el-date-picker clearable
                          v-model="form.applyJoinDate"
                          type="date"
                          value-format="yyyy-MM-dd"
                          :disabled="isView"
                          placeholder="请选择申请入党时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="入党时间" prop="joinDate">
          <el-date-picker clearable
                          v-model="form.joinDate"
                          type="date"
                          value-format="yyyy-MM-dd"
                          :disabled="isView"
                          placeholder="请选择入党时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="转正时间" prop="formalDate">
          <el-date-picker clearable
                          v-model="form.formalDate"
                          type="date"
                          value-format="yyyy-MM-dd"
                          :disabled="isView"
                          placeholder="请选择转正时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="党籍状态">
          <el-radio-group v-model="form.state" :disabled="isView">
            <el-radio
              v-for="dict in dict.type.party_state"
              :key="dict.value"
              :label="dict.value"
            >{{ dict.label }}
            </el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="是否失联">
          <el-radio-group v-model="form.contactState" :disabled="isView">
            <el-radio
              v-for="dict in dict.type.is_yes_no"
              :key="dict.value"
              :label="dict.value"
            >{{ dict.label }}
            </el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm" v-if="!isView">确 定</el-button>
        <el-button @click="cancel">{{ isView ? '关 闭' : '取 消' }}</el-button>
      </div>
    </el-dialog>

    <!-- 党员导入对话框 -->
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
import {addWisdom, delWisdom, getWisdom, listWisdom, updateWisdom} from "@/api/wisdom";
import {getToken} from "@/utils/auth";
import axios from "axios";

export default {
  name: "Wisdom",
  dicts: ['user_state','rural_nation', 'is_yes_no', 'rural_education', 'user_position', 'user_type', 'party_gender', 'work_position', 'party_state'],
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
      // 党员基本信息表格数据
      wisdomList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 是否为查看模式
      isView: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        name: null,
        phone: null,
        cardId: null,
        gender: null,
        race: null,
        address: null,
        birthTime: null,
        education: null,
        nationality: null,
        nativeState: null,
        position: null,
        retireState: null,
        userState: null,
        photoUrl: null,
        organization: null,
        post: null,
        category: null,
        applyJoinDate: null,
        joinDate: null,
        formalDate: null,
        state: null,
        contactState: null,
        updatedTime: null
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
          {required: true, message: "党员姓名不能为空", trigger: "blur"}
        ],
        phone: [
          {required: true, message: "手机号不能为空", trigger: "blur"}
        ],
        gender: [
          {required: true, message: "性别不能为空", trigger: "change"}
        ],
        race: [
          {required: true, message: "民族不能为空", trigger: "change"}
        ],
        userState: [
          {required: true, message: "党员状态不能为空", trigger: "blur"}
        ],
        category: [
          {required: true, message: "人员类别不能为空", trigger: "change"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询党员基本信息列表 */
    getList() {
      this.loading = true;
      listWisdom(this.queryParams).then(response => {
        this.wisdomList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.isView = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        name: null,
        phone: null,
        cardId: null,
        gender: null,
        race: null,
        address: null,
        birthTime: null,
        education: null,
        nationality: null,
        nativeState: "0",
        position: null,
        retireState: "0",
        userState: null,
        photoUrl: null,
        organization: null,
        post: null,
        category: null,
        applyJoinDate: null,
        joinDate: null,
        formalDate: null,
        state: "0",
        contactState: "0",
        createTime: null,
        updatedTime: null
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
      this.isView = false;
      this.open = true;
      this.title = "添加党员基本信息";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getWisdom(id).then(response => {
        this.form = response.data[0];
        this.isView = false;
        this.open = true;
        this.title = "修改党员基本信息";
      });
    },
    /** 查看按钮操作 */
    handleView(row) {
      this.reset();
      const id = row.id || this.ids
      getWisdom(id).then(response => {
        this.form = response.data[0];
        this.isView = true;
        this.open = true;
        this.title = "查看党员基本信息";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateWisdom(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addWisdom(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除党员基本信息编号为"' + ids + '"的数据项？').then(function () {
        return delWisdom(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导入按钮操作 */
    handleImport() {
      this.upload.title = "党员导入";
      this.upload.open = true;
    },
    /** 下载模板操作 */
    importTemplate() {
      const baseUrl = process.env.VUE_APP_BASE_API;
      const url = baseUrl + '/importOrExport';
      const xhr = new XMLHttpRequest();
      xhr.open('GET', url, true);
      xhr.setRequestHeader('Authorization', 'Bearer ' + getToken());
      xhr.setRequestHeader('type', '1');
      xhr.responseType = 'blob';
      xhr.onload = function() {
        if (this.status === 200) {
          const blob = this.response;
          const link = document.createElement('a');
          link.href = window.URL.createObjectURL(blob);
          link.download = `党员信息导入模版${new Date().getTime()}.xlsx`;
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
          "type": "1"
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

<style scoped>
::v-deep .el-divider__text {
  font-size: 32px;
}
</style>
