<template>
  <div>
    <el-upload
      ref="upload"
      class="upload-demo"
      :action="uploadFileUrl"
      :http-request="uploadFile"
      :multiple="!replaceContent"
      :limit="fileLimit"
      :on-remove="handleRemove"
      :file-list="showFileName ? fileList : []"
      :on-exceed="handleExceed"
      :on-preview="handlePreview"
      :before-upload="beforeUpload"
      :headers="headers"
      :before-remove="beforeRemove"
      :disabled="vals"
    >
      <el-button class="btn" type="primary" :disabled="vals">{{ title }}</el-button>
    </el-upload>
  </div>
</template>

<script>
import { getToken } from "@/utils/auth";
import axios from "axios";

export default {
  name: "MinIoFileUpload",
  props: {
    title: {
      type: String,
      default: "上传文件"
    },
    ios: {
      type: Boolean,
      default: true
    },
    fileTypes: {
      type: Array,
      default: function() {
        return ["pdf", "doc", "docx", "zip", "rar", "xls", "xlsx", "txt", "png", "jpg", "bmp", "jpeg", "gif"];
      }
    },
    value: {
      type: [String, Array, Object],
      default: function() {
        return null;
      }
    },
    val: {
      type: Boolean,
      default: true
    },
    vals: {
      type: Boolean,
      default: false
    },
    // 是否显示文件名
    showFileName: {
      type: Boolean,
      default: true
    },
    // 是否替换原内容（true=替换，false=追加）
    replaceContent: {
      type: Boolean,
      default: false
    },
    // 绑定的表单对象，当 value 为对象时使用
    formData: {
      type: Object,
      default: function() {
        return null;
      }
    },
    // 表单中存储文件路径字符串的字段名（默认 photo）
    photoField: {
      type: String,
      default: "photo"
    },
    // 表单中存储文件详情数组的字段名（默认 filePath）
    fileField: {
      type: String,
      default: "filePath"
    }
  },
  data() {
    return {
      fileList: [],
      fileType: this.fileTypes,
      fileSize: 50,
      fileLimit: 5,
      headers: {
        Authorization: "Bearer " + getToken()
      },
      uploadFileUrl: process.env.VUE_APP_BASE_API + "/village/file/put",
      downloadFileUrl: process.env.VUE_APP_BASE_API + "/village/file/download",
      url: "",
      srcList: []
    };
  },
  watch: {
    value: {
      handler: function(val) {
        this.hand(val);
      },
      deep: true,
      immediate: true
    }
  },
  created() {
    this.hand(this.value);
  },
  methods: {
    beforeUpload(file) {
      if (file.type !== "" && file.type !== null && file.type !== undefined) {
        var fileExtension = file.name.replace(/.+\./, "").toLowerCase();
        var isLt50M = file.size / 1024 / 1024 < 50;

        if (!isLt50M) {
          this.$message.error("上传文件大小不能超过 50MB!");
          var uid = file.uid;
          var index = this.$refs.upload.uploadFiles.findIndex(function(t) {
            return t.uid === uid;
          });
          this.$refs.upload.uploadFiles.splice(index, 1);
          return false;
        }

        if (this.fileType.includes(fileExtension)) {
          return true;
        }
        this.$message.error("上传文件请选择以下格式文件".concat(this.fileType.join("、")));
        var fileUid = file.uid;
        var fileIndex = this.$refs.upload.uploadFiles.findIndex(function(t) {
          return t.uid === fileUid;
        });
        this.$refs.upload.uploadFiles.splice(fileIndex, 1);
        return false;
      }
    },
    handleRemove(file, fileList) {
      this.fileList = this.fileList.filter(function(item) {
        return item.names !== file.names;
      });
      var fileNamesStr = this.getFileNamesString();
      if (this.formData) {
        this.formData[this.photoField] = fileNamesStr;
        this.formData[this.fileField] = this.fileList;
        this.$emit("input", this.formData);
      } else {
        this.$emit("input", fileNamesStr);
      }
      this.$message.success("删除成功");
    },
    handlePreview(file) {
      var _this = this;
      var fileName = file.names;
      if (file.names && file.names.indexOf('/') !== -1) {
        var match = file.names.match(/\/([^\/\?]+)(\?|$)/);
        if (match) {
          fileName = match[1];
        }
      }
      var downloadUrl = this.downloadFileUrl;
      if (fileName.indexOf('http') === 0) {
        fileName = fileName.substring(fileName.lastIndexOf('/') + 1).split('?')[0];
      }
      axios({
        method: "post",
        url: downloadUrl,
        headers: this.headers,
        params: { fileName: fileName },
        responseType: "blob"
      }).then(function(response) {
        var blob = new Blob([response.data], { type: response.headers["content-type"] || file.type });
        var link = document.createElement("a");
        var url = window.URL || window.webkitURL;
        var objectUrl = url.createObjectURL(blob);
        link.href = objectUrl;
        link.download = file.namess || file.name || fileName;
        document.body.appendChild(link);
        link.click();
        document.body.removeChild(link);
        url.revokeObjectURL(objectUrl);
      }).catch(function() {
        _this.$message.error("下载失败");
      });
    },
    beforeRemove(file, fileList) {
      return this.$confirm("确定移除 " + file.name + "?");
    },
    handleClose(index) {
      this.fileList.splice(index, 1);
      if (this.fileList.length === 0) {
        this.fileflag = true;
        this.$set(this.rules.url, 0, {
          required: true,
          validator: this.validatorUrl,
          trigger: "blur"
        });
      }
    },
    handleExceed() {
      this.$message({
        type: "warning",
        message: "超出最大上传文件数量的限制！"
      });
    },
    uploadFile(param) {
      var _this = this;
      var formData = new FormData();
      formData.append("file", param.file);

      axios({
        method: "post",
        url: this.uploadFileUrl,
        headers: this.headers,
        timeout: 30000,
        data: formData
      }).then(function(response) {
        var resData = response.data;
        if (resData && resData.code === 0) {
          var fileName = resData.data;
          var fileItem = {
            names: fileName,
            namess: param.file.name,
            types: param.file.type,
            name: param.file.name,
            type: param.file.type,
            status: "success",
            uid: param.file.uid
          };
          if (_this.replaceContent) {
            _this.fileList = [fileItem];
          } else {
            _this.fileList.push(fileItem);
          }
          var fileNamesStr = _this.getFileNamesString();
          var resultData = {
            file: fileName,
            files: fileNamesStr
          };
          if (_this.formData) {
            _this.formData[_this.photoField] = fileNamesStr;
            _this.formData[_this.fileField] = _this.fileList;
            _this.$emit("input", _this.formData);
          } else {
            _this.$emit("input", resultData);
          }
          _this.$message.success("上传成功");
        } else {
          _this.$message.error((resData && resData.msg) || "上传失败");
        }
      }).catch(function(error) {
        var fileUid = param.file.uid;
        var removeIndex = _this.$refs.upload.uploadFiles.findIndex(function(t) {
          return t.uid === fileUid;
        });
        _this.$refs.upload.uploadFiles.splice(removeIndex, 1);
        _this.$message.error("上传失败");
      });
    },
    handleSuccess() {
      this.$message.success("资料上传成功");
      var _this = this;
      setTimeout(function() {
        _this.str = true;
      }, 2000);
    },
    hand(value) {
      if (value === null || value === undefined || value === "") {
        this.fileList = [];
        return "";
      }
      // 如果是字符串（逗号分隔的文件路径）
      if (typeof value === "string") {
        var parts = value.split(",").map(function(s) { return s.trim(); }).filter(function(s) { return s !== ""; });
        this.fileList = parts.map(function(name) {
          return {
            names: name,
            name: name.substring(name.lastIndexOf("/") + 1) || name.substring(name.lastIndexOf("\\") + 1) || name,
            type: "image/jpeg",
            status: "success"
          };
        });
        return value;
      }
      // 如果是整个 form 对象（含 photo / filePath 字段）
      if (typeof value === "object" && !Array.isArray(value)) {
        var photoVal = value[this.photoField];
        var filePathVal = value[this.fileField];
        // 优先取 filePath 数组，其次取 photo 字符串
        if (filePathVal && Array.isArray(filePathVal) && filePathVal.length > 0) {
          var arr = filePathVal;
          arr.forEach(function(item) {
            item.name = item.namess || item.name;
            item.type = item.types || item.type;
          });
          this.fileList = arr;
          return this.getFileNamesString();
        }
        if (photoVal && typeof photoVal === "string" && photoVal.trim() !== "") {
          var photoParts = photoVal.split(",").map(function(s) { return s.trim(); }).filter(function(s) { return s !== ""; });
          this.fileList = photoParts.map(function(name) {
            return {
              names: name,
              name: name.substring(name.lastIndexOf("/") + 1) || name.substring(name.lastIndexOf("\\") + 1) || name,
              type: "image/jpeg",
              status: "success"
            };
          });
          return photoVal;
        }
        this.fileList = [];
        return "";
      }
      // 如果是数组
      var fileArr = Array.isArray(value) ? value : [];
      fileArr.forEach(function(item) {
        item.name = item.namess || item.name;
        item.type = item.types || item.type;
      });
      this.fileList = fileArr;
      return this.getFileNamesString();
    },
    // 将文件列表转换为逗号分隔的字符串
    getFileNamesString() {
      if (!this.fileList || this.fileList.length === 0) {
        return "";
      }
      return this.fileList.map(function(file) {
        return file.names;
      }).join(", ");
    },

  }
};
</script>

<style scoped>
.upload-demo {
  display: inline-block;
}

.btn {
  display: inline-block;
}
</style>
