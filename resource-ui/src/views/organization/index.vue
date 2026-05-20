<template>
  <div class="app-container">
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
      <el-col :span="1.5">
        <el-button
          type="info"
          plain
          icon="el-icon-sort"
          size="mini"
          @click="toggleExpandAll"
        >展开/折叠
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table
      v-if="refreshTable"
      v-loading="loading"
      :data="organizationList"
      row-key="id"
      :default-expand-all="isExpandAll"
      :tree-props="{children: 'children', hasChildren: 'hasChildren'}"
    >
      <el-table-column label="上级组织" prop="organization"/>
      <el-table-column label="组织全程" align="center" prop="organizationName"/>
      <el-table-column label="组织简称" align="center" prop="organizationNames"/>
      <el-table-column label="组织类别" align="center" prop="organizationType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.party_organization_type" :value="scope.row.organizationType"/>
        </template>
      </el-table-column>
      <el-table-column label="单位名称" align="center" prop="companyName"/>
      <el-table-column label="单位类别" align="center" prop="companyType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.company_type" :value="scope.row.companyType"/>
        </template>
      </el-table-column>
      <el-table-column label="是否显示" align="center" prop="state" width="100">
        <template slot-scope="scope">
          <el-switch
            v-model="scope.row.state"
            :active-value="0"
            :inactive-value="1"
            @change="handleStateChange(scope.row)"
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
            icon="el-icon-plus"
            @click="handleAdd(scope.row)"
          >新增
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

    <!-- 添加或修改党组织信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="600px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-divider content-position="left">党组织信息</el-divider>
        <el-form-item label="上级组织" prop="organization">
          <treeselect v-model="form.organization" :options="organizationOptions" :normalizer="normalizer"
                      placeholder="请选择上级组织"/>
        </el-form-item>
        <el-form-item label="组织全程" prop="organizationName">
          <el-input v-model="form.organizationName" placeholder="请输入组织全程"/>
        </el-form-item>
        <el-form-item label="组织简称" prop="organizationNames">
          <el-input v-model="form.organizationNames" placeholder="请输入组织简称"/>
        </el-form-item>
        <el-form-item label="成立时间" prop="establishDate">
          <el-date-picker clearable
                          v-model="form.establishDate"
                          type="date"
                          value-format="yyyy-MM-dd"
                          placeholder="选择成立时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="组织类别" prop="organizationType">
          <el-select v-model="form.organizationType" placeholder="请选择组织类别">
            <el-option
              v-for="dict in dict.type.party_organization_type"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="组织所在单位情况" prop="organizationDetails">
          <el-select v-model="form.organizationDetails" placeholder="请选择组织所在单位情况">
            <el-option
              v-for="dict in dict.type.party_organization_situation"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="组织简介" prop="organizationIntroduce">
          <el-input v-model="form.organizationIntroduce" placeholder="请输入组织简介"/>
        </el-form-item>
        <el-form-item label="联系地址" prop="organizationAddress">
          <el-input v-model="form.organizationAddress" placeholder="请输入联系地址"/>
        </el-form-item>
        <el-divider content-position="left">单位信息</el-divider>
        <el-form-item label="单位名称" prop="companyName">
          <el-input v-model="form.companyName" placeholder="请输入单位名称"/>
        </el-form-item>
        <el-form-item label="单位类别" prop="companyType">
          <el-select v-model="form.companyType" placeholder="请选择单位类别">
            <el-option
              v-for="dict in dict.type.company_type"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="单位建立党组织情况" prop="companyOrganizationDetails">
          <el-select v-model="form.companyOrganizationDetails" placeholder="请选择单位建立党组织情况">
            <el-option
              v-for="dict in dict.type.party_organization_situation"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="是否启用">
          <el-radio-group v-model="form.state">
            <el-radio
              v-for="dict in dict.type.is_yes_no"
              :key="dict.value"
              :label="parseInt(dict.value)"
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
import {
  addOrganization,
  delOrganization,
  getOrganization,
  listOrganization,
  updateOrganization
} from "@/api/organization/organization";
import Treeselect from "@riophae/vue-treeselect";
import "@riophae/vue-treeselect/dist/vue-treeselect.css";

export default {
  name: "Organization",
  dicts: ['company_type', 'is_yes_no', 'party_organization_situation', 'party_organization_type'],
  components: {
    Treeselect
  },
  data() {
    return {
      // 遮罩层
      loading: true,
      // 显示搜索条件
      showSearch: true,
      // 党组织信息表格数据
      organizationList: [],
      // 党组织信息树选项
      organizationOptions: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 是否展开，默认全部展开
      isExpandAll: true,
      // 重新渲染表格状态
      refreshTable: true,
      // 查询参数
      queryParams: {
        organization: null,
        organizationName: null,
        organizationNames: null,
        establishDate: null,
        organizationType: null,
        organizationDetails: null,
        organizationIntroduce: null,
        organizationAddress: null,
        companyName: null,
        companyType: null,
        companyOrganizationDetails: null,
        state: null,
        updatedTime: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        organization: [
          {required: true, message: "上级组织不能为空", trigger: "blur"}
        ],
        organizationName: [
          {required: true, message: "组织全程不能为空", trigger: "blur"}
        ],
        organizationNames: [
          {required: true, message: "组织简称不能为空", trigger: "blur"}
        ],
        establishDate: [
          {required: true, message: "成立时间不能为空", trigger: "blur"}
        ],
        organizationType: [
          {required: true, message: "组织类别不能为空", trigger: "change"}
        ],
        organizationDetails: [
          {required: true, message: "组织所在单位情况不能为空", trigger: "blur"}
        ],
      }
    };
  }
  ,
  created() {
    this.getList();
  }
  ,
  methods: {
    /** 查询党组织信息列表 */
    getList() {
      this.loading = true;
      listOrganization(this.queryParams).then(response => {
        this.organizationList = this.handleTree(response.rows, "id", "organization");
        this.loading = false;
      });
    }
    ,
    /** 转换党组织信息数据结构 */
    normalizer(node) {
      if (node.children && !node.children.length) {
        delete node.children;
      }
      return {
        id: node.id,
        label: node.organizationName,
        children: node.children
      };
    }
    ,
    /** 查询党组织信息下拉树结构 */
    getTreeselect() {
      listOrganization().then(response => {
        this.organizationOptions = [];
        const data = {id: 0, organizationName: '顶级节点', children: []};
        data.children = this.handleTree(response.rows, "id", "organization");
        this.organizationOptions.push(data);
      });
    }
    ,
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    }
    ,
    // 表单重置
    reset() {
      this.form = {
        id: null,
        organization: null,
        organizationName: null,
        organizationNames: null,
        establishDate: null,
        organizationType: null,
        organizationDetails: null,
        organizationIntroduce: null,
        organizationAddress: null,
        companyName: null,
        companyType: null,
        companyOrganizationDetails: null,
        state: 0,

        createTime: null,
        updatedTime: null
      };
      this.resetForm("form");
    }
    ,
    /** 搜索按钮操作 */
    handleQuery() {
      this.getList();
    }
    ,
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    }
    ,
    /** 新增按钮操作 */
    handleAdd(row) {
      this.reset();
      this.getTreeselect();
      if (row != null && row.id) {
        this.form.organization = row.id;
      } else {
        this.form.organization = 0;
      }
      this.open = true;
      this.title = "添加党组织信息";
    }
    ,
    /** 展开/折叠操作 */
    toggleExpandAll() {
      this.refreshTable = false;
      this.isExpandAll = !this.isExpandAll;
      this.$nextTick(() => {
        this.refreshTable = true;
      });
    }
    ,
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      this.getTreeselect();
      if (row != null) {
        this.form.organization = row.id;
      }
      getOrganization(row.id).then(response => {
        this.form = response.data[0];
        this.open = true;
        this.title = "修改党组织信息";
      });
    }
    ,
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateOrganization(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addOrganization(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    }
    ,
    /** 删除按钮操作 */
    handleDelete(row) {
      this.$modal.confirm('是否确认删除党组织信息编号为"' + row.id + '"的数据项？').then(function () {
        return delOrganization(row.id);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 状态切换操作 */
    handleStateChange(row) {
      getOrganization(row.id).then(res => {
        const data = res.data[0];
        data.state = row.state;
        updateOrganization(data).then(() => {
          this.$modal.msgSuccess("修改成功");
        }).catch(() => {
          row.state = row.state === 0 ? 1 : 0;
        });
      }).catch(() => {
        row.state = row.state === 0 ? 1 : 0;
      });
    }
  }
}
;
</script>
<style scoped>
::v-deep .el-divider__text {
  font-size: 32px;
}
</style>
