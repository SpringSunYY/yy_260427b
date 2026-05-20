<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="" prop="keyWord" style="width: 300px">
        <el-input
          style="width: 300px"
          v-model="queryParams.keyWord"
          placeholder="请输入时间标题/上报人/汇报人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-table v-loading="loading" :data="backlogList" @selection-change="handleSelectionChange">
      <el-table-column label="事件标题" align="center" prop="title"/>
      <el-table-column label="上报人" align="center" prop="reportPersonName"/>
      <el-table-column label="上报时间" align="center" prop="reportTime"/>
      <el-table-column label="事项状态" align="center" prop="treatmentStatus">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.backlog_treatment_status" :value="scope.row.treatmentStatus"/>
        </template>
      </el-table-column>
      <el-table-column label="是否显示" align="center" prop="status" width="100">
        <template slot-scope="scope">
          <el-switch
            v-model="scope.row.status"
            :active-value="0"
            :inactive-value="1"
            @change="handleStatusChange(scope.row)"
          ></el-switch>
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
          >我要处理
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

    <!-- 查看待办事项对话框 -->
    <el-dialog :title="title" :visible.sync="openView" width="500px" append-to-body>
      <el-form ref="viewForm" :model="viewData" label-width="80px">
        <el-form-item label="事件标题">
          <el-input :readonly="true" v-model="viewData.title" />
        </el-form-item>
        <el-form-item label="上报人">
          <el-input :readonly="true" v-model="viewData.reportPersonName" />
        </el-form-item>
        <el-form-item label="上报时间">
          <el-input :readonly="true" v-model="viewData.reportTime" />
        </el-form-item>
        <el-form-item label="上报事项">
          <el-input type="textarea" :readonly="true" v-model="viewData.reportMatter" />
        </el-form-item>
        <el-form-item label="处理措施">
          <el-input type="textarea" :readonly="true" v-model="viewData.treatmentMeasure" />
        </el-form-item>
        <el-form-item label="事项状态">
          <dict-tag :options="dict.type.backlog_treatment_status" :value="viewData.treatmentStatus"/>
        </el-form-item>
        <el-form-item label="是否显示">
          <dict-tag :options="dict.type.is_yes_no" :value="viewData.status"/>
        </el-form-item>
        <el-form-item label="资料">
          <MinIoFileUpload v-model="viewData" :form-data="viewData" photo-field="file" file-field="filePath" :readonly="true"/>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="openView = false">关 闭</el-button>
      </div>
    </el-dialog>

    <!-- 添加或修改待办事项对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="事件标题" prop="title">
          <el-input :readonly="true" v-model="form.title" placeholder="请输入事件标题"/>
        </el-form-item>
        <el-form-item label="上报人" prop="reportPersonName">
          <el-input :readonly="true" v-model="form.reportPersonName" placeholder="请输入上报人"/>
        </el-form-item>
        <el-form-item label="上报时间" prop="reportTime">
          <el-input :readonly="true" v-model="form.reportTime" placeholder="请输入上报时间"/>
        </el-form-item>
        <el-form-item label="上报事项" prop="reportMatter">
          <el-input :readonly="true" type="textarea" v-model="form.reportMatter" placeholder="请输入上报事项"/>
        </el-form-item>
        <el-form-item label="处理措施" prop="treatmentMeasure">
          <el-input v-model="form.treatmentMeasure" type="textarea" placeholder="请输入内容"/>
        </el-form-item>
        <el-form-item label="事项状态">
          <el-radio-group v-model="form.treatmentStatus">
            <el-radio
              v-for="dict in dict.type.backlog_treatment_status"
              :key="dict.value"
              :label="parseInt(dict.value)"
            >{{ dict.label }}
            </el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="是否显示">
          <el-radio-group v-model="form.status">
            <el-radio
              v-for="dict in dict.type.is_yes_no"
              :key="dict.value"
              :label="parseInt(dict.value)"
            >{{ dict.label }}
            </el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="资料">
          <MinIoFileUpload v-model="form" :form-data="form" photo-field="file" file-field="filePath"/>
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
import {addBacklog, delBacklog, getBacklog, listBacklog, updateBacklog} from "@/api/backlog/backlog";

export default {
  name: "Backlog",
  dicts: ['is_yes_no', 'backlog_treatment_status'],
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
      // 待办事项表格数据
      backlogList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 是否显示查看弹层
      openView: false,
      // 查看数据
      viewData: {},
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        title: null,
        reportPerson: null,
        reportTime: null,
        reportMatter: null,
        treatmentMeasure: null,
        treatmentStatus: null,
        status: null,
        reporter: null,
        file: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        title: [
          {required: false, message: "事件标题不能为空", trigger: "blur"}
        ],
        reportPerson: [
          {required: false, message: "上报人不能为空", trigger: "blur"}
        ],
        reportTime: [
          {required: false, message: "上报时间不能为空", trigger: "blur"}
        ],
        reportMatter: [
          {required: false, message: "上报事项不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询待办事项列表 */
    getList() {
      this.loading = true;
      listBacklog(this.queryParams).then(response => {
        this.backlogList = response.rows;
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
        title: null,
        reportPerson: null,
        reportTime: null,
        reportMatter: null,
        treatmentMeasure: null,
        treatmentStatus: 0,
        status: 0,
        reporter: null,
        file: null,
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
      this.title = "添加待办事项";
    },
    /** 查看按钮操作 */
    handleView(row) {
      this.viewData = row;
      this.openView = true;
      this.title = "查看待办事项";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getBacklog(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "处理待办事项";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateBacklog(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addBacklog(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除待办事项编号为"' + ids + '"的数据项？').then(function () {
        return delBacklog(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 状态切换操作 */
    handleStatusChange(row) {
      getBacklog(row.id).then(res => {
        const data = res.data;
        data.status = row.status;
        updateBacklog(data).then(() => {
          this.$modal.msgSuccess("修改成功");
        }).catch(() => {
          row.status = row.status === 0 ? 1 : 0;
        });
      }).catch(() => {
        row.status = row.status === 0 ? 1 : 0;
      });
    },
  }
};
</script>
