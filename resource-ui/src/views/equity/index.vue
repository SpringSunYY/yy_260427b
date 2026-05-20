<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="关键词" prop="word">
        <el-input
          v-model="queryParams.word"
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
    </el-row>

    <el-table v-loading="loading" :data="equityList" @selection-change="handleSelectionChange">
      <el-table-column label="产权名称" align="center" prop="propertyName"/>
      <el-table-column label="产权性质" align="center" prop="propertyRights">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.rural_property" :value="scope.row.propertyRights"/>
        </template>
      </el-table-column>
      <el-table-column label="产权类型" align="center" prop="propertyType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.rural_property_type" :value="scope.row.propertyType"/>
        </template>
      </el-table-column>
      <el-table-column label="核资金额" align="center" prop="fundingAmount"/>
      <el-table-column label="核资时间" align="center" prop="verificationTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.verificationTime, '{y}-{m}-{d}') }}</span>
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

    <!-- 添加或修改产权管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
        <el-divider content-position="left">基本信息</el-divider>
        <el-form-item label="产权名称" prop="propertyName">
          <el-input v-model="form.propertyName" placeholder="请输入产权名称"/>
        </el-form-item>
        <el-form-item label="产权性质" prop="propertyRights">
          <el-select v-model="form.propertyRights" placeholder="请选择产权性质">
            <el-option
              v-for="dict in dict.type.rural_property"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="产权类型" prop="propertyType">
          <el-select v-model="form.propertyType" placeholder="请选择产权类型">
            <el-option
              v-for="dict in dict.type.rural_property_type"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="核资金额" prop="fundingAmount">
          <el-input v-model="form.fundingAmount" placeholder="请输入核资金额"/>
        </el-form-item>
        <el-form-item label="核资时间" prop="verificationTime">
          <el-date-picker clearable
                          v-model="form.verificationTime"
                          type="date"
                          value-format="yyyy-MM-dd"
                          placeholder="请选择核资时间">
          </el-date-picker>
        </el-form-item>
        <el-divider content-position="left">成员组成</el-divider>
        <el-form-item label="理事会成员" prop="council">
          <el-input v-model="form.council" placeholder="请输入理事会成员"/>
        </el-form-item>
        <el-form-item label="监事会成员" prop="supervisor">
          <el-input v-model="form.supervisor" placeholder="请输入监事会成员"/>
        </el-form-item>
        <el-form-item label="股东(成员)大会" prop="shareholders">
          <el-input v-model="form.shareholders" placeholder="请输入股东(成员)大会"/>
        </el-form-item>
        <el-form-item label="股东占比" prop="shareholderRatio">
          <div class="shareholder-table">
            <el-table :data="form.shareholderRatio" border style="width: 100%">
              <el-table-column label="股东名称" prop="shareholderName">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.shareholderName" placeholder="请输入股东名称" />
                </template>
              </el-table-column>
              <el-table-column label="股东占比" prop="shareholderRatio">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.shareholderRatio" placeholder="请输入占比" />
                </template>
              </el-table-column>
              <el-table-column label="操作" width="80" align="center">
                <template slot-scope="scope">
                  <el-button type="text" size="small" @click="handleRemoveShareholder(scope.$index)">移除</el-button>
                </template>
              </el-table-column>
            </el-table>
            <el-button type="primary" plain size="small" class="mt10" @click="handleAddShareholder">添加</el-button>
          </div>
        </el-form-item>
        <el-form-item label="章程" prop="charter">
          <el-input v-model="form.charter" type="textarea" placeholder="请输入内容"/>
        </el-form-item>
        <el-form-item label="介绍" prop="introduce">
          <el-input v-model="form.introduce" type="textarea" placeholder="请输入内容"/>
        </el-form-item>
        <el-form-item label="资料上传" prop="dataUpload">
          <MinIoFileUpload v-model="form" :form-data="form" photo-field="dataUpload" file-field="filePath"/>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {addEquity, delEquity, getEquity, listEquity, updateEquity} from "@/api/equity/equity";

export default {
  name: "Equity",
  dicts: ['rural_property', 'rural_property_type'],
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
      // 产权管理表格数据
      equityList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        propertyName: null,
        propertyRights: null,
        propertyType: null,
        fundingAmount: null,
        verificationTime: null,
        council: null,
        supervisor: null,
        shareholders: null,
        charter: null,
        introduce: null,
        dataUpload: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        propertyName: [
          { required: true, message: "产权名称不能为空", trigger: "blur" }
        ],
        propertyRights: [
          { required: true, message: "产权性质不能为空", trigger: "change" }
        ],
        propertyType: [
          { required: true, message: "产权类型不能为空", trigger: "change" }
        ],
        fundingAmount: [
          { required: true, message: "核资金额不能为空", trigger: "blur" }
        ],
        verificationTime: [
          { required: true, message: "核资时间不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询产权管理列表 */
    getList() {
      this.loading = true;
      listEquity(this.queryParams).then(response => {
        this.equityList = response.rows;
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
        propertyName: null,
        propertyRights: null,
        propertyType: null,
        fundingAmount: null,
        verificationTime: null,
        council: null,
        supervisor: null,
        shareholders: null,
        charter: null,
        introduce: null,
        dataUpload: null,
        shareholderRatio: [],
        remark: null,
        createTime: null,
        updateTime: null
      };
      this.resetForm("form");
    },
    /** 添加股东 */
    handleAddShareholder() {
      if (!this.form.shareholderRatio) {
        this.form.shareholderRatio = [];
      }
      this.form.shareholderRatio.push({
        id: null,
        cqid: null,
        shareholderName: '',
        ratio: ''
      });
    },
    /** 移除股东 */
    handleRemoveShareholder(index) {
      this.form.shareholderRatio.splice(index, 1);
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
      this.title = "添加产权管理";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getEquity(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改产权管理";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateEquity(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addEquity(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除产权管理编号为"' + ids + '"的数据项？').then(function () {
        return delEquity(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
  }
};
</script>
<style scoped>
::v-deep .el-divider__text {
  font-size: 32px;
}
.shareholder-table {
  width: 100%;
}
.mt10 {
  margin-top: 10px;
}
</style>
