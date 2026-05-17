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
<!--      <el-col :span="1.5">-->
<!--        <el-button-->
<!--          type="success"-->
<!--          plain-->
<!--          icon="el-icon-edit"-->
<!--          size="mini"-->
<!--          :disabled="single"-->
<!--          @click="handleUpdate"-->
<!--          v-hasPermi="['system:building:edit']"-->
<!--        >修改-->
<!--        </el-button>-->
<!--      </el-col>-->
<!--      <el-col :span="1.5">-->
<!--        <el-button-->
<!--          type="danger"-->
<!--          plain-->
<!--          icon="el-icon-delete"-->
<!--          size="mini"-->
<!--          :disabled="multiple"-->
<!--          @click="handleDelete"-->
<!--          v-hasPermi="['system:building:remove']"-->
<!--        >删除-->
<!--        </el-button>-->
<!--      </el-col>-->
<!--      <el-col :span="1.5">-->
<!--        <el-button-->
<!--          type="warning"-->
<!--          plain-->
<!--          icon="el-icon-download"-->
<!--          size="mini"-->
<!--          @click="handleExport"-->
<!--          v-hasPermi="['system:building:export']"-->
<!--        >导出-->
<!--        </el-button>-->
<!--      </el-col>-->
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

    <el-table v-loading="loading" :data="buildingList" @selection-change="handleSelectionChange">
      <el-table-column label="楼房户主" align="center" prop="houseOwner"/>
      <el-table-column label="家庭人口" align="center" prop="familyPopulation"/>
      <el-table-column label="所在位置" align="center" prop="address"/>
      <el-table-column label="使用权类型" align="center" prop="useType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.building_use_type" :value="scope.row.useType"/>
        </template>
      </el-table-column>
      <el-table-column label="登记面积" align="center" prop="registeredArea"/>
      <el-table-column label="建造年份" align="center" prop="constructionTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.constructionTime, '{y}-{m}-{d}') }}</span>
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

    <!-- 添加或修改楼房对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="900px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="楼房户主" prop="houseOwner">
              <el-input v-model="form.houseOwner" placeholder="请输入楼房户主"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="家庭人口" prop="familyPopulation">
              <el-input v-model="form.familyPopulation" placeholder="请输入家庭人口"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="所在位置" prop="address">
              <el-input v-model="form.address" placeholder="请输入所在位置"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="使用权类型" prop="useType">
              <el-select v-model="form.useType" placeholder="请选择使用权类型">
                <el-option
                  v-for="dict in dict.type.building_use_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="登记面积" prop="registeredArea">
              <el-input v-model="form.registeredArea" placeholder="请输入登记面积"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="不予登记面积" prop="noRegisteredArea">
              <el-input v-model="form.noRegisteredArea" placeholder="请输入不予登记面积"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="独自使用面积" prop="exclusiveUseOfArea">
              <el-input v-model="form.exclusiveUseOfArea" placeholder="请输入独自使用面积"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="共用分摊面积" prop="shareTheApportionedArea">
              <el-input v-model="form.shareTheApportionedArea" placeholder="请输入共用分摊面积"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="原使用权人" prop="formerlyUserMan">
              <el-input v-model="form.formerlyUserMan" placeholder="请输入原使用权人"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="原土地证书号" prop="formerlyLandDeedId">
              <el-input v-model="form.formerlyLandDeedId" placeholder="请输入原土地证书号"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="建造年份" prop="constructionTime">
              <el-date-picker clearable
                              v-model="form.constructionTime"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择建造年份">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="房屋结构" prop="construction">
              <el-input v-model="form.construction" placeholder="请输入房屋结构"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="房产证编号" prop="propertyOwnershipCertificateId">
              <el-input v-model="form.propertyOwnershipCertificateId" placeholder="请输入房产证编号"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="房屋照片">
              <MinIoFileUpload v-model="form" :form-data="form" photo-field="photo" file-field="filePath"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 楼房导入对话框 -->
    <el-dialog :title="upload.title" :visible.sync="upload.open" width="400px" append-to-body>
      <el-upload
        ref="upload"
        :limit="1"
        accept=".xlsx, .xls"
        :headers="upload.headers"
        :action="upload.url"
        :disabled="upload.isUploading"
        :on-progress="handleFileUploadProgress"
        :on-success="handleFileSuccess"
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
import {listBuilding, getBuilding, delBuilding, addBuilding, updateBuilding} from "@/api/basics/building";
import {getToken} from "@/utils/auth";
import axios from "axios";
import MinIoFileUpload from "@/components/MinIoFileUpload/index.vue";

export default {
  name: "Building",
  components: {MinIoFileUpload},
  dicts: ['building_use_type'],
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
      // 楼房表格数据
      buildingList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        keyWord: null,
      },
      // 表单参数
      form: {},
      // 导入参数
      upload: {
        open: false,
        title: "",
        isUploading: false,
        headers: {Authorization: "Bearer " + getToken()},
        url: process.env.VUE_APP_BASE_API + "/importOrExport"
      },
      // 表单校验
      rules: {}
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询楼房列表 */
    getList() {
      this.loading = true;
      listBuilding(this.queryParams).then(response => {
        this.buildingList = response.rows;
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
        houseOwner: null,
        familyPopulation: null,
        address: null,
        useType: null,
        registeredArea: null,
        noRegisteredArea: null,
        exclusiveUseOfArea: null,
        shareTheApportionedArea: null,
        formerlyUserMan: null,
        formerlyLandDeedId: null,
        constructionTime: null,
        construction: null,
        propertyOwnershipCertificateId: null,
        photo: null,
        remark: null,
        createTime: null,
        updateTime: null,
        filePath: null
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
      this.title = "添加楼房";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getBuilding(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改楼房";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateBuilding(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addBuilding(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除楼房编号为"' + ids + '"的数据项？').then(function () {
        return delBuilding(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导入按钮操作 */
    handleImport() {
      this.upload.title = "楼房导入";
      this.upload.open = true;
    },
    /** 下载模板操作 */
    importTemplate() {
      const baseUrl = process.env.VUE_APP_BASE_API;
      const url = baseUrl + '/importOrExport';
      const xhr = new XMLHttpRequest();
      xhr.open('GET', url, true);
      xhr.setRequestHeader('Authorization', 'Bearer ' + getToken());
      xhr.setRequestHeader('type', '2');
      xhr.responseType = 'blob';
      xhr.onload = function() {
        if (this.status === 200) {
          const blob = this.response;
          const link = document.createElement('a');
          link.href = window.URL.createObjectURL(blob);
          link.download = `楼房信息导入模板${new Date().getTime()}.xlsx`;
          document.body.appendChild(link);
          link.click();
          document.body.removeChild(link);
          window.URL.revokeObjectURL(link.href);
        }
      };
      xhr.send();
    },
    // 文件上传中处理
    handleFileUploadProgress(event, file, fileList) {
      this.upload.isUploading = true;
    },
    // 文件上传成功处理
    handleFileSuccess(response, file, fileList) {
      this.upload.open = false;
      this.upload.isUploading = false;
      this.$refs.upload.clearFiles();
      this.$alert("<div style='overflow: auto;overflow-x: hidden;max-height: 70vh;padding: 10px 20px 0;'>" + response.msg + "</div>", "导入结果", {dangerouslyUseHTMLString: true});
      this.getList();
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
          "type": "2"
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
