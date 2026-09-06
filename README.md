# 🚀 CrewUp

**CrewUp** — это современное Android-приложение для поиска, создания и управления локальными мероприятиями. Разработано с фокусом на минималистичный дизайн и плавный пользовательский опыт (UX).

## 🛠 Технологический стек
Проект построен на современных стандартах Android-разработки:
* **Язык:** [Kotlin](https://kotlinlang.org/)
* **UI:** [Jetpack Compose](https://developer.android.com/jetpack/compose) (Декларативный UI, Navigation, Material 3)
* **Архитектура:** Clean Architecture (Domain, Data, Presentation) + MVVM
* **Внедрение зависимостей (DI):** [Dagger Hilt](https://dagger.dev/hilt/)
* **База данных и Авторизация:** [Firebase Authentication](https://firebase.google.com/products/auth)

## 📱 Функционал (в разработке)
- [x] Полноценная навигация с использованием Jetpack Navigation Compose
- [x] UI/UX экранов: Онбординг, Авторизация, Лента, Поиск, Создание события, Профиль
- [ ] Регистрация и авторизация пользователей через Firebase
- [ ] База данных событий (Firebase Firestore)
- [ ] Профиль пользователя и управление подписками

## 🏗 Структура проекта
Приложение строго следует принципам **Clean Architecture**, разделяя ответственность на слои:
* `domain/` — Бизнес-логика, интерфейсы репозиториев и модели данных.
* `data/` — Реализация репозиториев, работа с Firebase и внешними API.
* `presentation/` — UI-компоненты (Jetpack Compose) и ViewModels.
* `di/` — Модули внедрения зависимостей (Hilt).

## 🚀 Как запустить проект
1. Склонируйте репозиторий:
   ```bash
   git clone [https://github.com/ВАШ_ЛОГИН/CrewUp.git](https://github.com/ВАШ_ЛОГИН/CrewUp.git)