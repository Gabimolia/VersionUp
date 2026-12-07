# Version Components

## Idea

Ability for user to define a version component. Instead of trying to map every possible version combination, we make it abstract.
The user should be able to define the components himself.

For example:
```
v2026.11.29.7-alpha-rc.1-ABC
```

In this case `v` is a **Prefix Component**. `alpha` is a **Suffix Component**.
For prefix  components, we can define the spacer **after**. For suffix components, we define it **before**.
