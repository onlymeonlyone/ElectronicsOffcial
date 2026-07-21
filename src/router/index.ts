import { createRouter, createWebHistory } from "vue-router";

import Home from "@/pages/Home.vue";
import Departments from "@/pages/Department.vue";
import About from "@/pages/About.vue";
import Forum from "@/pages/Forum.vue";
import ForumPost from "@/pages/ForumPost.vue";
import Layout from "@/components/Layout.vue";

const router = createRouter({
  history: createWebHistory(),
  routes: [
    {
      path: "/",
      component: Layout,
      redirect: "/home",
      children: [
        {
          name: "zhuye",
          path: "/home",
          component: Home
        },
        {
          name: "departments",
          path: "/departments",
          component: Departments,
        },
        {
          name: "guanyu",
          path: "/about",
          component: About,
        },
        {
          name: "forum",
          path: "/forum",
          component: Forum,
        },
        {
          name: "forumPost",
          path: "/forum/:id",
          component: ForumPost,
        },
      ],
    },
  ],
});

export default router;
