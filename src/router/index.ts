import { createRouter, createWebHistory } from "vue-router";

import Home from "@/pages/Home.vue";
import Departments from "@/pages/Department.vue";
import About from "@/pages/About.vue";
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
      ],
    },
  ],
});

export default router;
