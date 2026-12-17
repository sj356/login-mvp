# 用例图（UC-01 ~ UC-05）

![用例图](use-case-diagram.png)

- 参与者：**用户**（主参与者）、**系统（预置凭证常量）**（辅助参与者）。
- 核心用例 **UC-01 登录验证** 包含 `«include»` **UC-02 非空校验** 与 **UC-03 凭证匹配**。
- 凭证匹配成功时 `«extend»` **UC-04 生成可审计 Token**（AC-1、AC-1-1）；
  匹配失败时 `«extend»` **UC-05 拒绝并返回 null**（AC-2、AC-3、AC-4）。

用例规约（含主成功场景、扩展场景、后置条件、业务规则）见
`docs/requirements/software-requirements.md` §4。