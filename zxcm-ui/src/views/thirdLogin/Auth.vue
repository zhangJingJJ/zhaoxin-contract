<template>
  <div class="page" />
</template>

<script>
import { oauthAdminUrl } from '@/api/qywx/user'

export default {
  name: 'Auth',
  computed: {
    url() {
      return window.location.href
    }
  },
  created() {
    this.getAdminOauthUrl()
  },
  methods: {
    getAdminOauthUrl() {
      const oauthCallback = encodeURI(
        window.location.protocol +
          '//' +
          window.location.host +
          '/wxCallback'
      )
      // console.log(oauthCallback)
      const params = { oauth_callback: oauthCallback }
      oauthAdminUrl(params).then((res) => {
        window.location.href = res.data.oauth_url
      })
    }
  }
}
</script>
