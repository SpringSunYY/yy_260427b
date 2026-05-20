<template>
  <div class="operation-container">
    <el-main>
      <el-card class="main-card">
        <div slot="header" class="card-header">
          <i class="el-icon-setting"></i>
          <span>运营管理配置</span>
        </div>
        <el-form :model="arr[0]" label-width="120px" label-position="left" class="operation-form">
          <el-divider content-position="left"><i class="el-icon-picture"></i> 登录与LOGO配置</el-divider>

          <div class="form-row">
            <el-form-item label="后台登录页名称" class="form-item-inline">
              <el-input v-model="form.name" placeholder="请输入后台登录页名称" clearable/>
            </el-form-item>
            <el-form-item label="大数据平台名称" class="form-item-inline">
              <el-input v-model="form.names" placeholder="请输入大数据平台名称" clearable/>
            </el-form-item>
          </div>

          <div class="form-row">
            <el-form-item label="触屏端上报标题" class="form-item-inline">
              <el-input v-model="form.namess" placeholder="请输入触屏端标题名称" clearable/>
            </el-form-item>
          </div>

          <div class="upload-section">
            <div class="upload-item">
              <div class="upload-label">后台登录页背景</div>
              <div class="upload-content">
                <MinIoFileUpload :value="arr[0].files" :showFileName="false" :replaceContent="true"
                                 @input="(e) => handleUpload(e, 'sign', 0)"/>
                <div v-if="url" class="preview-image">
                  <el-image :src="url" fit="cover" :preview-src-list="[url]">
                    <div slot="error" class="image-slot">
                      <i class="el-icon-picture-outline"></i>
                    </div>
                  </el-image>
                  <span class="image-tip">背景图片</span>
                </div>
              </div>
            </div>

            <div class="upload-item">
              <div class="upload-label">小程序LOGO</div>
              <div class="upload-content">
                <MinIoFileUpload :value="arr[2].files" :showFileName="false" :replaceContent="true"
                                 @input="(e) => handleUpload(e, 'logo', 2)"/>
                <div v-if="url1" class="preview-image">
                  <el-image :src="url1" fit="contain" :preview-src-list="[url1]">
                    <div slot="error" class="image-slot">
                      <i class="el-icon-picture-outline"></i>
                    </div>
                  </el-image>
                  <span class="image-tip">LOGO</span>
                </div>
              </div>
            </div>

            <div class="upload-item">
              <div class="upload-label">大数据中间动图</div>
              <div class="upload-content">
                <MinIoFileUpload :value="arr[3].files" :showFileName="false" :replaceContent="true" :fileTypes="['gif']"
                                 @input="(e) => handleUpload(e, 'chart', 3)"/>
                <div v-if="url33" class="preview-image">
                  <el-image :src="url33" fit="contain" :preview-src-list="[url33]">
                    <div slot="error" class="image-slot">
                      <i class="el-icon-picture-outline"></i>
                    </div>
                  </el-image>
                  <span class="image-tip">动图</span>
                </div>
              </div>
            </div>
          </div>

          <el-divider content-position="left"><i class="el-icon-menu"></i> 小程序轮播图配置</el-divider>

          <div class="table-section">
            <!-- 小程序主页轮播 -->
            <div class="table-block">
              <div class="block-title"><i class="el-icon-data-line"></i> 小程序主页轮播</div>
              <el-table :data="arr1" border stripe class="config-table">
                <el-table-column label="图片" width="180">
                  <template slot-scope="scope">
                    <MinIoFileUpload :value="scope.row.files" :showFileName="false" :replaceContent="true"
                                     @input="(e) => updateSwiperFile('arr1', scope.$index, e)"/>
                    <div v-if="getSwiperUrl(scope.$index, 'arr1')" class="table-preview">
                      <el-image :src="getSwiperUrl(scope.$index, 'arr1')" fit="cover"/>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column label="上传时间" width="200">
                  <template slot-scope="scope">
                    <el-date-picker
                      v-model="scope.row.fileTime"
                      type="datetime"
                      placeholder="选择时间"
                      value-format="yyyy-MM-dd HH:mm:ss"
                      style="width: 100%;"
                    />
                  </template>
                </el-table-column>
                <el-table-column label="排序" width="100">
                  <template slot-scope="scope">
                    <el-input-number v-model="scope.row.orderNumber" :min="0" :max="999" controls-position="right"
                                     style="width: 100%;"/>
                  </template>
                </el-table-column>
              </el-table>
            </div>

            <!-- 小程序智慧党建大图 -->
            <div class="table-block">
              <div class="block-title"><i class="el-icon-office-building"></i> 小程序智慧党建大图</div>
              <el-table :data="arr2" border stripe class="config-table">
                <el-table-column label="图片" width="180">
                  <template slot-scope="scope">
                    <MinIoFileUpload :value="scope.row.files" :showFileName="false" :replaceContent="true"
                                     @input="(e) => updateSwiperFile('arr2', scope.$index, e)"/>
                    <div v-if="getSwiperUrl(scope.$index, 'arr2')" class="table-preview">
                      <el-image :src="getSwiperUrl(scope.$index, 'arr2')" fit="cover"/>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column label="上传时间" width="200">
                  <template slot-scope="scope">
                    <el-date-picker
                      v-model="scope.row.fileTime"
                      type="datetime"
                      placeholder="选择时间"
                      value-format="yyyy-MM-dd HH:mm:ss"
                      style="width: 100%;"
                    />
                  </template>
                </el-table-column>
                <el-table-column label="排序" width="100">
                  <template slot-scope="scope">
                    <el-input-number v-model="scope.row.orderNumber" :min="0" :max="999" controls-position="right"
                                     style="width: 100%;"/>
                  </template>
                </el-table-column>
              </el-table>
            </div>

            <!-- 小程序数字乡村大图 -->
            <div class="table-block">
              <div class="block-title"><i class="el-icon-house"></i> 小程序数字乡村大图</div>
              <el-table :data="arr3" border stripe class="config-table">
                <el-table-column label="图片" width="180">
                  <template slot-scope="scope">
                    <MinIoFileUpload :value="scope.row.files" :showFileName="false" :replaceContent="true"
                                     @input="(e) => updateSwiperFile('arr3', scope.$index, e)"/>
                    <div v-if="getSwiperUrl(scope.$index, 'arr3')" class="table-preview">
                      <el-image :src="getSwiperUrl(scope.$index, 'arr3')" fit="cover"/>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column label="上传时间" width="200">
                  <template slot-scope="scope">
                    <el-date-picker
                      v-model="scope.row.fileTime"
                      type="datetime"
                      placeholder="选择时间"
                      value-format="yyyy-MM-dd HH:mm:ss"
                      style="width: 100%;"
                    />
                  </template>
                </el-table-column>
                <el-table-column label="排序" width="100">
                  <template slot-scope="scope">
                    <el-input-number v-model="scope.row.orderNumber" :min="0" :max="999" controls-position="right"
                                     style="width: 100%;"/>
                  </template>
                </el-table-column>
              </el-table>
            </div>
          </div>

          <div class="form-footer">
            <el-button type="primary" icon="el-icon-check" @click="onClick" class="save-btn">保存配置</el-button>
          </div>
        </el-form>
      </el-card>
    </el-main>
  </div>
</template>

<script>
import MinIoFileUpload from '@/components/MinIoFileUpload'
import {listOperation, updateOperation} from '@/api/operation'
import axios from 'axios'
import {getToken} from "@/utils/auth";

export default {
  name: "OperationIndex",
  components: {
    MinIoFileUpload
  },
  data() {
    return {
      fileType: ["gif"],
      form: {
        name: "",
        names: "",
        namess: ""
      },
      arr: [
        {name: "", type: "sign", file: "", fileTime: "", orderNumber: 1},
        {name: "", type: "bigData", file: "", fileTime: "", orderNumber: 1},
        {name: "小程序LOGO", type: "logo", file: "", fileTime: "", orderNumber: 1},
        {name: "", type: "chart", file: "", fileTime: "", orderNumber: 1},
        {name: "", type: "title", file: "", fileTime: "", orderNumber: 1}
      ],
      arr1: [
        {name: "小程序主页轮播图", type: "applets", file: "", fileTime: "", orderNumber: ""},
        {name: "小程序主页轮播图", type: "applets", file: "", fileTime: "", orderNumber: ""},
        {name: "小程序主页轮播图", type: "applets", file: "", fileTime: "", orderNumber: ""}
      ],
      arr2: [
        {name: "小程序智慧党建图", type: "wisdomParty", file: "", fileTime: "", orderNumber: ""},
        {name: "小程序智慧党建图", type: "wisdomParty", file: "", fileTime: "", orderNumber: ""},
        {name: "小程序智慧党建图", type: "wisdomParty", file: "", fileTime: "", orderNumber: ""}
      ],
      arr3: [
        {name: "小程序数字乡村图", type: "digitalVillage", file: "", fileTime: "", orderNumber: ""},
        {name: "小程序数字乡村图", type: "digitalVillage", file: "", fileTime: "", orderNumber: ""},
        {name: "小程序数字乡村图", type: "digitalVillage", file: "", fileTime: "", orderNumber: ""}
      ],
      url: "",
      url1: "",
      url10: "",
      url11: "",
      url12: "",
      url20: "",
      url21: "",
      url22: "",
      url30: "",
      url31: "",
      url32: "",
      url33: ""
    };
  },
  created() {
    this.getProductPage();
  },
  methods: {
    getProductPage() {
      listOperation().then(res => {
        var data = res.data;
        this.arr1 = [];
        this.arr2 = [];
        this.arr3 = [];
        data.forEach(item => {
          delete item.createTime;
          delete item.updatedTime;
          item.files = item.files || "";
          item.file = item.file || "";
          if (item.type === "sign") {
            this.form.name = item.name;
            this.url = item.files;
            this.arr[0] = item;
          } else if (item.type === "bigData") {
            this.form.names = item.name;
            this.arr[1] = item;
          } else if (item.type === "chart") {
            this.arr[3] = item;
          } else if (item.type === "title") {
            this.form.namess = item.name;
            this.arr[4] = item;
          } else if (item.type === "logo") {
            this.url1 = item.files;
            this.arr[2] = item;
          } else if (item.type === "applets") {
            this.arr1.push(item);
          } else if (item.type === "wisdomParty") {
            this.arr2.push(item);
          } else if (item.type === "digitalVillage") {
            this.arr3.push(item);
          }
        });
        this.url10 = this.arr1[0] ? this.arr1[0].files : "";
        this.url11 = this.arr1[1] ? this.arr1[1].files : "";
        this.url12 = this.arr1[2] ? this.arr1[2].files : "";
        this.url20 = this.arr2[0] ? this.arr2[0].files : "";
        this.url21 = this.arr2[1] ? this.arr2[1].files : "";
        this.url22 = this.arr2[2] ? this.arr2[2].files : "";
        this.url30 = this.arr3[0] ? this.arr3[0].files : "";
        this.url31 = this.arr3[1] ? this.arr3[1].files : "";
        this.url32 = this.arr3[2] ? this.arr3[2].files : "";
        this.url33 = this.arr[3] ? this.arr[3].files : "";
      });
    },
    getSwiperUrl(index, type) {
      if (type === 'arr1') {
        return [this.url10, this.url11, this.url12][index] || "";
      } else if (type === 'arr2') {
        return [this.url20, this.url21, this.url22][index] || "";
      } else if (type === 'arr3') {
        return [this.url30, this.url31, this.url32][index] || "";
      }
      return "";
    },
    // 判断是否是完整URL
    isFullUrl(str) {
      return str && str.indexOf('http') === 0;
    },
    // 从URL中提取文件名
    extractFileName(url) {
      if (!url) return "";
      var match = url.match(/\/([^\/\?]+)(\?|$)/);
      return match ? match[1] : "";
    },
    handleUpload(result, type, arrIndex) {
      if (!result) return;
      var fileName = result.file || "";
      var fileUrl = result.files || "";
      if (this.isFullUrl(fileUrl)) {
        if (type === 'sign') {
          this.arr[0].file = this.extractFileName(fileUrl);
          this.arr[0].files = fileUrl;
          this.url = fileUrl;
        } else if (type === 'logo') {
          this.arr[2].file = this.extractFileName(fileUrl);
          this.arr[2].files = fileUrl;
          this.url1 = fileUrl;
        } else if (type === 'chart') {
          this.arr[3].file = this.extractFileName(fileUrl);
          this.arr[3].files = fileUrl;
          this.url33 = fileUrl;
        }
        return;
      }
      var baseApi = process.env.VUE_APP_BASE_API;
      axios({
        method: "post",
        headers: {
          Authorization: "Bearer " + getToken()
        },
        url: baseApi + "/village/file/look",
        params: {fileName: fileName}
      }).then(res => {
        if (res.data && res.data.code === 0) {
          fileUrl = res.data.data;
          if (type === 'sign') {
            this.arr[0].file = fileName;
            this.arr[0].files = fileUrl;
            this.url = fileUrl;
          } else if (type === 'logo') {
            this.arr[2].file = fileName;
            this.arr[2].files = fileUrl;
            this.url1 = fileUrl;
          } else if (type === 'chart') {
            this.arr[3].file = fileName;
            this.arr[3].files = fileUrl;
            this.url33 = fileUrl;
          }
        }
      });
    },
    updateSwiperFile(arrName, index, result) {
      if (!result) return;
      var fileName = result.file || "";
      var fileUrl = result.files || "";
      if (this.isFullUrl(fileUrl)) {
        var fn = this.extractFileName(fileUrl);
        if (arrName === 'arr1') {
          this.arr1[index].file = fn;
          this.arr1[index].files = fileUrl;
          this['url1' + index] = fileUrl;
        } else if (arrName === 'arr2') {
          this.arr2[index].file = fn;
          this.arr2[index].files = fileUrl;
          this['url2' + index] = fileUrl;
        } else if (arrName === 'arr3') {
          this.arr3[index].file = fn;
          this.arr3[index].files = fileUrl;
          this['url3' + index] = fileUrl;
        }
        return;
      }
      var baseApi = process.env.VUE_APP_BASE_API;
      axios({
        method: "post",
        headers: {
          Authorization: "Bearer " + getToken()
        },
        url: baseApi + "/village/file/look",
        params: {fileName: fileName}
      }).then(res => {
        if (res.data && res.data.code === 0) {
          fileUrl = res.data.data;
          if (arrName === 'arr1') {
            this.arr1[index].file = fileName;
            this.arr1[index].files = fileUrl;
            this['url1' + index] = fileUrl;
          } else if (arrName === 'arr2') {
            this.arr2[index].file = fileName;
            this.arr2[index].files = fileUrl;
            this['url2' + index] = fileUrl;
          } else if (arrName === 'arr3') {
            this.arr3[index].file = fileName;
            this.arr3[index].files = fileUrl;
            this['url3' + index] = fileUrl;
          }
        }
      });
    },
    onClick() {
      this.arr[0].name = this.form.name;
      this.arr[1].name = this.form.names;
      this.arr[4].name = this.form.namess;
      var data = [];
      data = this.arr;
      this.arr1.forEach(item => data.push(item));
      this.arr2.forEach(item => data.push(item));
      this.arr3.forEach(item => data.push(item));
      updateOperation(data).then(() => {
        this.$message.success("操作成功");
        this.getProductPage();
      });
    }
  }
};
</script>

<style scoped>
.operation-container {
  background: #f5f7fa;
  min-height: calc(100vh - 84px);
}

.main-card {
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.card-header {
  font-size: 18px;
  font-weight: 600;
  color: #303133;
}

.card-header i {
  margin-right: 8px;
  color: #409eff;
}

.operation-form {
  padding: 0 20px;
}

.form-row {
  display: flex;
  gap: 20px;
  flex-wrap: wrap;
}

.form-item-inline {
  flex: 1;
  min-width: 280px;
}

.upload-section {
  display: flex;
  gap: 30px;
  flex-wrap: wrap;
  padding: 20px;
  background: #fafafa;
  border-radius: 8px;
  margin-bottom: 20px;
}

.upload-item {
  flex: 1;
  min-width: 280px;
  max-width: 350px;
}

.upload-label {
  font-size: 14px;
  color: #606266;
  margin-bottom: 12px;
  font-weight: 500;
}

.upload-content {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.preview-image {
  width: 120px;
  height: 80px;
  border: 1px solid #dcdfe6;
  border-radius: 6px;
  overflow: hidden;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  background: #fff;
}

.preview-image .el-image {
  width: 100%;
  height: 100%;
}

.image-slot {
  display: flex;
  justify-content: center;
  align-items: center;
  width: 100%;
  height: 100%;
  color: #909399;
}

.image-tip {
  font-size: 12px;
  color: #909399;
  text-align: center;
  padding: 4px 0;
}

.table-section {
  display: flex;
  flex-direction: column;
  gap: 30px;
}

.table-block {
  background: #fff;
  padding: 20px;
  border-radius: 8px;
  border: 1px solid #ebeef5;
}

.block-title {
  font-size: 15px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 15px;
  padding-bottom: 10px;
  border-bottom: 2px solid #409eff;
  display: flex;
  align-items: center;
  gap: 8px;
}

.block-title i {
  color: #409eff;
}

.config-table {
  margin-top: 10px;
}

.table-preview {
  margin-top: 10px;
  width: 100px;
  height: 60px;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  overflow: hidden;
}

.table-preview .el-image {
  width: 100%;
  height: 100%;
}

.form-footer {
  margin-top: 30px;
  padding: 20px 0;
  text-align: center;
  border-top: 1px solid #ebeef5;
}

.save-btn {
  padding: 12px 40px;
  font-size: 16px;
}
</style>
