<template>

</template>

<script>
import { oauthAdminUrl } from "@/api/qywx";

export default {
  name: "Auth",
  created() {
	uni.showLoading();
    this.getAdminOauthUrl();
  },
  computed: {
    url() {
      return window.location.href;
    },
  },
  methods: {
    getAdminOauthUrl() {
      let oauthCallback = encodeURI(
        window.location.protocol +
          "//" +
          window.location.host +
          "/pages/qywx/authCallback"
      );
      oauthAdminUrl(oauthCallback).then((res) => {
        window.location.href = res.data.oauth_url;
      });
    },
  },
};
</script>
