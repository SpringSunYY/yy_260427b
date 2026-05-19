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

    <el-table v-loading="loading" :data="yuanlinList" @selection-change="handleSelectionChange">
      <el-table-column label="年份" align="center" prop="time"/>
      <el-table-column label="绿化覆盖面积 (单位公顷)" align="center" prop="coverArea"/>
      <el-table-column label="绿化覆盖率 (%)" align="center" prop="fractionOfCoverage"/>
      <el-table-column label="绿地面积 (单位公顷)" align="center" prop="area"/>
      <el-table-column label="绿地率" align="center" prop="greeningRate"/>
      <el-table-column label="公园绿地面积(单位公顷)" align="center" prop="parkGreenArea"/>
      <el-table-column label="人均公园绿地面积(平方米/人)" align="center" prop="perCapita"/>
      <el-table-column label="公园个数" align="center" prop="park"/>
      <el-table-column label="免费公园个数" align="center" prop="freePark"/>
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

    <!-- 添加或修改园林绿化对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="600px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="200px" >
        <el-form-item label="年份" prop="time">
          <el-date-picker clearable
                          v-model="form.time"
                          type="year"
                          value-format="yyyy"
                          placeholder="请选择年份">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="绿化覆盖面积 (单位公顷)" prop="coverArea">
          <el-input-number style="width: 100%" :precision="2" v-model="form.coverArea"
                           placeholder="请输入绿化覆盖面积 (单位公顷)"/>
        </el-form-item>
        <el-form-item label="绿化覆盖率 (%)" prop="fractionOfCoverage">
          <el-input-number style="width: 100%" :precision="2" v-model="form.fractionOfCoverage"
                           placeholder="请输入绿化覆盖率 (%)"/>
        </el-form-item>
        <el-form-item label="绿地面积 (单位公顷)" prop="area">
          <el-input-number style="width: 100%" :precision="2" v-model="form.area"
                           placeholder="请输入绿地面积 (单位公顷)"/>
        </el-form-item>
        <el-form-item label="绿地率" prop="greeningRate">
          <el-input-number style="width: 100%" :precision="2" v-model="form.greeningRate" placeholder="请输入绿地率"/>
        </el-form-item>
        <el-form-item label="公园绿地面积(单位公顷)" prop="parkGreenArea">
          <el-input-number style="width: 100%" :precision="2" v-model="form.parkGreenArea"
                           placeholder="请输入公园绿地面积(单位公顷)"/>
        </el-form-item>
        <el-form-item label="人均公园绿地面积(平方米/人)" prop="perCapita">
          <el-input-number style="width: 100%" :precision="2" v-model="form.perCapita"
                           placeholder="请输入人均公园绿地面积(平方米/人)"/>
        </el-form-item>
        <el-form-item label="公园个数" prop="park">
          <el-input-number style="width: 100%" v-model="form.park" placeholder="请输入公园个数"/>
        </el-form-item>
        <el-form-item label="免费公园个数" prop="freePark">
          <el-input-number style="width: 100%" v-model="form.freePark" placeholder="请输入免费公园个数"/>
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
import {addYuanlin, delYuanlin, getYuanlin, listYuanlin, updateYuanlin} from "@/api/country/yuanlin";

export default {
  name: "Yuanlin",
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
      // 园林绿化表格数据
      yuanlinList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        coverArea: null,
        fractionOfCoverage: null,
        area: null,
        greeningRate: null,
        parkGreenArea: null,
        perCapita: null,
        park: null,
        freePark: null,
        time: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {}
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询园林绿化列表 */
    getList() {
      this.loading = true;
      listYuanlin(this.queryParams).then(response => {
        this.yuanlinList = response.rows;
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
        coverArea: null,
        fractionOfCoverage: null,
        area: null,
        greeningRate: null,
        parkGreenArea: null,
        perCapita: null,
        park: null,
        freePark: null,
        time: null,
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
      this.title = "添加园林绿化";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getYuanlin(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改园林绿化";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateYuanlin(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addYuanlin(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除园林绿化编号为"' + ids + '"的数据项？').then(function () {
        return delYuanlin(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
  }
};
</script>
