# 📱 Creating SplashScreen & Login UI

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Material Design 3](https://img.shields.io/badge/Material%20Design%203-757575?style=for-the-badge&logo=materialdesign&logoColor=white)

Projeto Android nativo desenvolvido em **Kotlin** com foco na implementação da **Android 12+ SplashScreen API** e construção de uma tela de autenticação responsiva utilizando **Material Design 3** e **ViewBinding**.

---
## Visual
<img width="220"  alt="image" src="https://github.com/user-attachments/assets/c8abb407-d4df-4ba5-b6aa-d94d81865a42" />
<img width="220"  alt="image" src="https://github.com/user-attachments/assets/371ea6b9-ba84-4c79-a335-7d6b2779e7ae" />



## ✨ Funcionalidades Implementadas

- **SplashScreen API (`androidx.core:core-splashscreen`):**
  - Tema customizado (`Theme.Splash`) com ícone centralizado, cor de fundo e imagem de branding.
  - Controle de permanência na tela via `setKeepOnScreenCondition` antes de exibir o conteúdo principal.
- **Tela de Login Responsiva:**
  - Layout adaptável com `ScrollView` e `ConstraintLayout` (`Guideline` proporcional e `windowSoftInputMode="adjustResize"`).
  - Campos de entrada com `TextInputLayout` e `TextInputEditText` para e-mail e senha.
  - Alternador visual de visibilidade de senha (`password_toggle`) utilizando `<selector>` customizado (`alternar_olho_senha.xml`).
  - Feedbacks iniciais de interação nos botões de acesso e cadastro via `Toast`.

---

## 🛠️ Tecnologias & Recursos

| Recurso | Descrição |
| :--- | :--- |
| **Linguagem** | Kotlin |
| **Interface (UI)** | XML, ConstraintLayout, ScrollView, Material Components |
| **Arquitetura de View** | ViewBinding |
| **Splash Screen** | AndroidX Core SplashScreen (`installSplashScreen`) |

---

## 📂 Estrutura Principal

```text
app/src/main/
├── java/com/example/creating_splashscreen/
│   └── MainActivity.kt              # Configuração da SplashScreen e eventos da tela de login
└── res/
    ├── drawable/
    │   └── alternar_olho_senha.xml  # Selector (state_checked) para exibir/ocultar senha
    ├── layout/
    │   └── activity_main.xml        # Layout da tela de login com TextInputLayout
    └── values/
        ├── themes.xml               # Tema base da aplicação (Material 3)
        └── theme_splashscreen.xml   # Tema dedicado da SplashScreen


