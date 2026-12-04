# Зміни до бібліотеки PetriObjModelPaint

Оригінал: https://github.com/StetsenkoInna/PetriObjModelPaint
Скомпільована змінена версія використовується в проєкті як lib/petri-math.jar.
Файли взято з локальної копії бібліотеки, завантаженої на початку роботи (жовтень 2026).

| Файл | Що змінено |
|---|---|
| FunRand.java | додано метод `erlang(double timeMean, int k)`: x = −(τ/k)·ln(r₁·…·r_k) |
| PetriT.java | у `generateTimeServ()` додано гілку `"erlang2"` → `FunRand.erlang(parametr, 2)` |
| SetTransition.java | у вікно параметрів переходу додано пункт `erlang2` (список розподілів, setTimeDelay, getTimeDelay) |
| PetriTransitionTableModel.java | `erlang2` додано до `DISTRIBUTION_OPTIONS` для табличного редактора |