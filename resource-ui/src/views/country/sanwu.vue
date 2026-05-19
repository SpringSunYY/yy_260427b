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
    </el-row>

    <el-table v-loading="loading" :data="sanwuList" @selection-change="handleSelectionChange">
      <el-table-column label="三务类型" align="center" prop="type">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sanwu_type" :value="scope.row.type"/>
        </template>
      </el-table-column>
      <el-table-column label="标题" align="center" prop="title"/>
      <el-table-column label="公开范围" align="center" prop="scope">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sanwu_scope" :value="scope.row.scope"/>
        </template>
      </el-table-column>
      <el-table-column label="三务周期" align="center" prop="period"/>
      <el-table-column label="公开状态" align="center" prop="status" width="100">
        <template slot-scope="scope">
          <el-switch
            v-model="scope.row.status"
            active-value="0"
            inactive-value="1"
            @change="handleStatusChange(scope.row)"
          ></el-switch>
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

    <!-- 添加或修改三务公开对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="三务类型" prop="type">
          <el-select v-model="form.type" placeholder="请选择三务类型">
            <el-option
              v-for="dict in dict.type.sanwu_type"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入标题"/>
        </el-form-item>
        <el-form-item label="三务周期" prop="period">
          <el-date-picker
            v-model="form.period"
            type="daterange"
            range-separator="至"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
            placeholder="请选择三务周期"
          />
        </el-form-item>
        <el-form-item label="公开范围">
          <el-radio-group v-model="form.scope">
            <el-radio
              v-for="dict in dict.type.sanwu_scope"
              :key="dict.value"
              :label="dict.value"
            >{{ dict.label }}
            </el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="三务内容">
          <editor v-model="form.summarize" :min-height="192"/>
        </el-form-item>
        <el-form-item label="资料上传">
          <MinIoFileUpload v-model="form" :form-data="form" photo-field="file" file-field="filePath"/>
        </el-form-item>
        <el-form-item label="公开状态">
          <el-radio-group v-model="form.status">
            <el-radio
              v-for="dict in dict.type.sanwu_status"
              :key="dict.value"
              :label="dict.value"
            >{{ dict.label }}
            </el-radio>
          </el-radio-group>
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
import {addSanwu, delSanwu, getSanwu, listSanwu, updateSanwu} from "@/api/country/sanwu";

export default {
  name: "Sanwu",
  dicts: ['sanwu_type', 'sanwu_scope', 'sanwu_status'],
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
      // 三务公开表格数据
      sanwuList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        type: null,
        title: null,
        scope: null,
        summarize: null,
        plan: null,
        file: null,
        status: null,
        period: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        type: [
          {required: true, message: "三务类型不能为空", trigger: "change"}
        ],
        title: [
          {required: true, message: "标题不能为空", trigger: "blur"}
        ],
        scope: [
          {required: true, message: "公开范围不能为空", trigger: "blur"}
        ],
        period: [
          {required: true, message: "三务周期不能为空", trigger: "blur"}
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询三务公开列表 */
    getList() {
      this.loading = true;
      listSanwu(this.queryParams).then(response => {
        this.sanwuList = response.rows;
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
        type: null,
        title: null,
        scope: "0",
        summarize: null,
        plan: null,
        file: null,
        status: "0",
        createTime: null,
        updateTime: null,
        period: null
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
      this.title = "添加三务公开";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getSanwu(id).then(response => {
        this.form = response.data;
        // 将字符串格式 period 转换为数组格式供日期选择器使用
        if (this.form.period && typeof this.form.period === 'string') {
          const periodArr = this.form.period.split('--');
          this.form.period = periodArr.length === 2 ? periodArr : null;
        }
        this.open = true;
        this.title = "修改三务公开";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          // 将数组格式 period 转换为字符串格式
          const submitData = { ...this.form };
          if (Array.isArray(submitData.period)) {
            submitData.period = submitData.period.map(date => {
              const d = new Date(date);
              const year = d.getFullYear();
              const month = String(d.getMonth() + 1).padStart(2, '0');
              const day = String(d.getDate()).padStart(2, '0');
              return `${year}-${month}-${day}`;
            }).join('--');
          }
          if (this.form.id != null) {
            updateSanwu(submitData).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addSanwu(submitData).then(response => {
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
      this.$modal.confirm('是否确认删除三务公开编号为"' + ids + '"的数据项？').then(function () {
        return delSanwu(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 状态切换 */
    handleStatusChange(row) {
      updateSanwu(row).then(response => {
        this.$modal.msgSuccess("状态修改成功");
      });
    }
  }
};
</script>
