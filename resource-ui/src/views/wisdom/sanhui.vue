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
          v-hasPermi="['wisdom:sanhui:add']"
        >新增
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="sanhuiList" @selection-change="handleSelectionChange">
      <el-table-column label="栏目" align="center" prop="catalogue">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sanhui_catalogue" :value="scope.row.catalogue"/>
        </template>
      </el-table-column>
      <el-table-column label="主题" align="center" prop="theme"/>
      <el-table-column label="会议时间" align="center" prop="meetingDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.meetingDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="地点" align="center" prop="address"/>
      <el-table-column label="状态" align="center" prop="status" width="100">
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

    <!-- 添加或修改三会一课对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="栏目" prop="catalogue">
          <el-select v-model="form.catalogue" placeholder="请选择栏目">
            <el-option
              v-for="dict in dict.type.sanhui_catalogue"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="地点" prop="address">
          <el-input v-model="form.address" placeholder="请输入地点"/>
        </el-form-item>
        <el-form-item label="主题" prop="theme">
          <el-input v-model="form.theme" placeholder="请输入主题"/>
        </el-form-item>
        <el-form-item label="会议时间" prop="meetingDate">
          <el-date-picker clearable
                          v-model="form.meetingDate"
                          type="date"
                          value-format="yyyy-MM-dd"
                          placeholder="请选择会议时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="会议要求" prop="requirement">
          <el-input v-model="form.requirement" type="textarea" placeholder="请输入内容"/>
        </el-form-item>
        <el-form-item label="会议内容" prop="content">
          <el-input v-model="form.content" type="textarea" placeholder="请输入内容"/>
        </el-form-item>
        <el-form-item label="主持人" prop="hostId">
          <el-select
            v-model="form.hostIdList"
            multiple
            filterable
            placeholder="请选择主持人"
            :filter-method="filterHost"
            @focus="getPartyList"
          >
            <el-option
              v-for="item in filteredHostOptions"
              :key="item.id"
              :label="item.name"
              :value="item.id">
              <span style="float:left">{{ item.name }}</span>
              <span style="float:right;color:#8492a6;font-size:13px">{{ item.phone }}</span>
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="记录人" prop="recordId">
          <el-select
            v-model="form.recordIdList"
            multiple
            filterable
            placeholder="请选择记录人"
            @focus="getPartyList"
          >
            <el-option
              v-for="item in partyOptions"
              :key="item.id"
              :label="item.name"
              :value="item.id">
              <span style="float:left">{{ item.name }}</span>
              <span style="float:right;color:#8492a6;font-size:13px">{{ item.phone }}</span>
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="人员" prop="partyList">
          <el-select
            v-model="form.partyList"
            multiple
            filterable
            placeholder="请选择人员"
            @focus="getPartyList"
          >
            <el-option
              v-for="item in partyOptions"
              :key="item.id"
              :label="item.name"
              :value="item.id">
              <span style="float:left">{{ item.name }}</span>
              <span style="float:right;color:#8492a6;font-size:13px">{{ item.phone }}</span>
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="附件">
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
import {addSanhui, delSanhui, getSanhui, listSanhui, updateSanhui} from "@/api/wisdom/sanhui";
import {listWisdom} from "@/api/wisdom";

export default {
  name: "Sanhui",
  dicts: ['is_yes_no', 'sanhui_catalogue'],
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
      // 三会一课表格数据
      sanhuiList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        catalogue: null,
        address: null,
        theme: null,
        meetingDate: null,
        requirement: null,
        content: null,
        hostId: null,
        recordId: null,
        personnel: null,
        file: null,
        updatedTime: null,
        status: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        column: [
          { required: true, message: "栏目不能为空", trigger: "change" }
        ],
        address: [
          { required: true, message: "地点不能为空", trigger: "blur" }
        ],
        theme: [
          { required: true, message: "主题不能为空", trigger: "blur" }
        ],
        meetingDate: [
          { required: true, message: "会议时间不能为空", trigger: "blur" }
        ],
        requirement: [
          { required: true, message: "要求不能为空", trigger: "blur" }
        ],
        content: [
          { required: true, message: "会议内容不能为空", trigger: "blur" }
        ],
        hostId: [
          { required: true, message: "主持人不能为空", trigger: "blur" }
        ],
        recordId: [
          { required: true, message: "记录人不能为空", trigger: "blur" }
        ],
        personnelId: [
          { required: true, message: "人员不能为空", trigger: "blur" }
        ],
      },
      // 党员列表
      partyOptions: [],
      // 主持人过滤后的列表
      filteredHostOptions: [],
      // 原始对象数组（用于提交时还原）
      partyData: {
        hostIdList: [],
        recordIdList: [],
        partyList: []
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询三会一课列表 */
    getList() {
      this.loading = true;
      listSanhui(this.queryParams).then(response => {
        this.sanhuiList = response.rows;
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
        catalogue: null,
        address: null,
        theme: null,
        meetingDate: null,
        requirement: null,
        content: null,
        hostId: null,
        recordId: null,
        hostIdList: [],
        recordIdList: [],
        partyList: [],
        partyData: {
          hostIdList: [],
          recordIdList: [],
          partyList: []
        },
        personnel: null,
        file: null,
        createTime: null,
        updatedTime: null,
        status: 0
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
      this.title = "添加三会一课";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      const id = row.id || this.ids
      getSanhui(id).then(response => {
        this.form = response.data;
        const selectedParty = [
          ...(response.data.hostIdList || []),
          ...(response.data.recordIdList || []),
          ...(response.data.partyList || [])
        ];
        // 保存原始对象，供 submitForm 还原
        this.partyData.hostIdList = response.data.hostIdList || [];
        this.partyData.recordIdList = response.data.recordIdList || [];
        this.partyData.partyList = response.data.partyList || [];
        this.getPartyList(selectedParty, () => {
          this.form.hostIdList = (response.data.hostIdList || []).map(item => item.id);
          this.form.recordIdList = (response.data.recordIdList || []).map(item => item.id);
          this.form.partyList = (response.data.partyList || []).map(item => item.id);
          this.open = true;
          this.title = "修改三会一课";
        });
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          const submitData = {...this.form};
          // 将选中的 id 数组还原为对象数组（优先用原始数据，新增时用 partyOptions）
          if (submitData.hostIdList && submitData.hostIdList.length > 0) {
            submitData.hostIdList = submitData.hostIdList.map(id => {
              return this.partyData.hostIdList.find(item => item.id === id)
                || this.partyOptions.find(item => item.id === id);
            }).filter(Boolean);
          }
          if (submitData.recordIdList && submitData.recordIdList.length > 0) {
            submitData.recordIdList = submitData.recordIdList.map(id => {
              return this.partyData.recordIdList.find(item => item.id === id)
                || this.partyOptions.find(item => item.id === id);
            }).filter(Boolean);
          }
          if (submitData.partyList && submitData.partyList.length > 0) {
            submitData.partyList = submitData.partyList.map(id => {
              return this.partyData.partyList.find(item => item.id === id)
                || this.partyOptions.find(item => item.id === id);
            }).filter(Boolean);
          }
          if (submitData.id != null) {
            updateSanhui(submitData).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addSanhui(submitData).then(response => {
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
      this.$modal.confirm('是否确认删除三会一课编号为"' + ids + '"的数据项？').then(function () {
        return delSanhui(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 状态切换 */
    handleStatusChange(row) {
      updateSanhui(row).then(response => {
        this.$modal.msgSuccess("修改成功");
      }).catch(() => {
        row.status = row.status === 0 ? 1 : 0;
      });
    },
    /** 获取党员列表 */
    getPartyList(selectedParty = [], callback) {
      listWisdom({pageNum: 1, pageSize: 9999}).then(response => {
        const dbRows = response.rows || [];
        const uniqueMap = {};
        [...dbRows, ...selectedParty].forEach(item => { uniqueMap[item.id] = item; });
        this.partyOptions = Object.values(uniqueMap);
        this.filteredHostOptions = [...this.partyOptions];
        if (callback) callback(this.partyOptions);
      });
    },
    /** 主持人搜索过滤 */
    filterHost(val) {
      this.filteredHostOptions = val
        ? this.partyOptions.filter(item => item.name.indexOf(val) > -1)
        : [...this.partyOptions];
    }
  }
};
</script>
