<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { message } from 'ant-design-vue'
import {
  KeyOutlined,
  SafetyOutlined,
  CheckCircleOutlined,
  QuestionCircleOutlined,
} from '@ant-design/icons-vue'
import { saveApiConfig, getApiConfigList } from '@/api/configController'

// API 密钥配置列表
const apiConfigs = ref([
  {
    key: 'DASHSCOPE_API_KEY',
    label: '通义千问 API Key',
    description: '用于 AI 生成标题、大纲、正文和配图分析',
    link: 'https://bailian.console.aliyun.com/',
    value: '',
    required: true,
  },
  {
    key: 'PEXELS_API_KEY',
    label: 'Pexels API Key',
    description: '用于检索高质量无版权图片进行配图',
    link: 'https://www.pexels.com/api/',
    value: '',
    required: true,
  },
  {
    key: 'OPENAI_API_KEY',
    label: 'OpenAI API Key（可选）',
    description: '启用 GPT-4o 作为主力模型，获得更好的正文生成效果',
    link: 'https://platform.openai.com/api-keys',
    value: '',
    required: false,
  },
])

const loading = ref(false)
const saving = ref(false)

// 加载已保存的配置
const loadConfigs = async () => {
  loading.value = true
  try {
    const res = await getApiConfigList()
    if (res.data.code === 0 && res.data.data) {
      const saved = res.data.data
      apiConfigs.value.forEach((cfg) => {
        if (saved[cfg.key]) {
          cfg.value = saved[cfg.key]
        }
      })
    }
  } catch (error) {
    console.error('加载配置失败:', error)
  } finally {
    loading.value = false
  }
}

// 保存配置
const handleSave = async () => {
  // 校验必填项
  for (const cfg of apiConfigs.value) {
    if (cfg.required && !cfg.value.trim()) {
      message.warning(`请填写 ${cfg.label}`)
      return
    }
  }

  saving.value = true
  try {
    const body: Record<string, string> = {}
    apiConfigs.value.forEach((cfg) => {
      if (cfg.value.trim()) {
        body[cfg.key] = cfg.value.trim()
      }
    })

    const res = await saveApiConfig(body)
    if (res.data.code === 0) {
      message.success('API 密钥已保存')
    } else {
      message.error('保存失败: ' + res.data.message)
    }
  } catch (error) {
    message.error('保存失败，请重试')
  } finally {
    saving.value = false
  }
}

onMounted(() => {
  loadConfigs()
})
</script>

<template>
  <div class="settings-page">
    <!-- 页面头部 -->
    <div class="page-header">
      <div class="header-container">
        <div class="header-content">
          <h1 class="page-title">API 密钥配置</h1>
          <p class="page-subtitle">配置您的 API 密钥以使用 AI 创作功能</p>
        </div>
      </div>
    </div>

    <div class="container">
      <!-- 说明卡片 -->
      <a-card class="info-card">
        <div class="info-content">
          <SafetyOutlined class="info-icon" />
          <div>
            <h3>密钥安全说明</h3>
            <p>您的 API 密钥仅存储在数据库中，仅用于调用 AI 服务。请勿将密钥分享给他人。</p>
          </div>
        </div>
      </a-card>

      <!-- 配置表单 -->
      <a-card class="config-card" :loading="loading">
        <a-form layout="vertical">
          <div
            v-for="cfg in apiConfigs"
            :key="cfg.key"
            class="config-item"
          >
            <a-form-item
              :label="cfg.label"
              :required="cfg.required"
            >
              <div class="input-wrapper">
                <a-input-password
                  v-model:value="cfg.value"
                  :placeholder="`请输入${cfg.label}`"
                  size="large"
                  class="config-input"
                />
                <a-tooltip :title="cfg.description">
                  <QuestionCircleOutlined class="input-tip" />
                </a-tooltip>
              </div>
              <div class="config-meta">
                <a
                  :href="cfg.link"
                  target="_blank"
                  class="config-link"
                >
                  去获取 {{ cfg.label }}
                </a>
                <span v-if="cfg.required" class="config-required">必填</span>
                <span v-else class="config-optional">可选</span>
              </div>
            </a-form-item>
          </div>

          <a-form-item>
            <a-button
              type="primary"
              size="large"
              :loading="saving"
              @click="handleSave"
              class="save-btn"
            >
              <template #icon>
                <CheckCircleOutlined />
              </template>
              保存配置
            </a-button>
          </a-form-item>
        </a-form>
      </a-card>
    </div>
  </div>
</template>

<style scoped>
.settings-page {
  min-height: calc(100vh - 72px);
  background: var(--color-background);
}

.page-header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  padding: 48px 24px;
  text-align: center;
}

.page-title {
  font-size: 28px;
  font-weight: 700;
  color: #fff;
  margin: 0 0 8px;
}

.page-subtitle {
  font-size: 16px;
  color: rgba(255, 255, 255, 0.85);
  margin: 0;
}

.container {
  max-width: 720px;
  margin: 0 auto;
  padding: 24px;
}

.info-card {
  margin-bottom: 24px;
  border-radius: 12px;
}

.info-content {
  display: flex;
  align-items: flex-start;
  gap: 16px;
}

.info-icon {
  font-size: 28px;
  color: #667eea;
  margin-top: 4px;
  flex-shrink: 0;
}

.info-content h3 {
  margin: 0 0 4px;
  font-size: 16px;
}

.info-content p {
  margin: 0;
  color: var(--color-text-muted);
  font-size: 14px;
}

.config-card {
  border-radius: 12px;
}

.config-item {
  padding: 16px 0;
  border-bottom: 1px solid var(--color-border);
}

.config-item:last-child {
  border-bottom: none;
}

.input-wrapper {
  display: flex;
  align-items: center;
  gap: 8px;
}

.config-input {
  flex: 1;
}

.input-tip {
  font-size: 18px;
  color: var(--color-text-muted);
  cursor: help;
}

.config-meta {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-top: 6px;
}

.config-link {
  font-size: 13px;
  color: var(--color-primary);
}

.config-required {
  font-size: 12px;
  color: #ff4d4f;
  background: #fff2f0;
  padding: 2px 8px;
  border-radius: 4px;
}

.config-optional {
  font-size: 12px;
  color: #999;
  background: #f5f5f5;
  padding: 2px 8px;
  border-radius: 4px;
}

.save-btn {
  width: 100%;
  height: 48px;
  font-size: 16px;
  border-radius: 8px;
}
</style>
