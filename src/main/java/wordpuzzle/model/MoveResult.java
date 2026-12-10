package wordpuzzle.model;

public enum MoveResult {
    IGNORED,          // ничего не поменялось
    UPDATED,          // состояние изменилось — перерисовать
    WORD_SOLVED,      // слово собрано верно — спросить пользователя
    MISTAKE_CLEARED   // была ошибка — хвост сброшен, перерисовать
}
