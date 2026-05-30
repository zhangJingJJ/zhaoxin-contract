<template>
  <div class="page" />
</template>

<script>
import { oauthAdminLogin } from '@/api/qywx/user'

export default {
  name: 'AuthCallback',
  computed: {
    url() {
      return window.location.href
    }
  },
  created() {
    this.authLogin()
  },
  methods: {
    authLogin() {
      oauthAdminLogin({ code: this.$route.query.code }).then((res) => {
        window.location.href = window.location.protocol + '//' + window.location.host + '/sso?token=' + res.data.loginToken
      })
    }
  }
}
</script>
