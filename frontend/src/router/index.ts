import { createRouter, createWebHistory } from "vue-router";
import EntityManagement from "../views/EntityManagement.vue";
import WebServiceOperations from "../views/WebServiceOperations.vue";

const routes = [
  {
    path: "/",
    redirect: "/entity-management",
  },
  {
    path: "/entity-management",
    name: "EntityManagement",
    component: EntityManagement,
  },
  {
    path: "/web-service-operations",
    name: "WebServiceOperations",
    component: WebServiceOperations,
  },
];

const router = createRouter({
  history: createWebHistory(),
  routes,
});

export default router;
