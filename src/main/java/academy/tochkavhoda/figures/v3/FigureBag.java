package academy.tochkavhoda.figures.v3;

import org.apache.commons.collections4.Bag;
import org.apache.commons.collections4.bag.HashBag;

public class FigureBag {
    private Bag<Figure> bag;

    /**
     * Создает FigureBag с пустым Bag<Figure>.
     * В качестве имплементации Bag используется HashBag.
     */
    public FigureBag() {
        this.bag = new HashBag<>();
    }

    /**
     * Добавляет 1 копию фигуры в FigureBag.
     *
     * @param figure фигура для добавления
     */
    public void addFigure(Figure figure) {
        if (figure != null) {
            bag.add(figure);
        }
    }

    /**
     * Добавляет copies копий фигуры в FigureBag.
     *
     * @param figure фигура для добавления
     * @param copies количество копий
     */
    public void addFigure(Figure figure, int copies) {
        if (figure != null && copies > 0) {
            bag.add(figure, copies);
        }
    }

    /**
     * Удаляет все копии фигуры из FigureBag.
     *
     * @param figure фигура для удаления
     * @return true, если удаление произошло, иначе false
     */
    public boolean removeFigure(Figure figure) {
        if (figure == null) {
            return false;
        }
        int count = bag.getCount(figure);
        if (count > 0) {
            bag.remove(figure, count);
            return true;
        }
        return false;
    }

    /**
     * Удаляет не более чем copies копий фигуры из FigureBag.
     *
     * @param figure фигура для удаления
     * @param copies максимальное количество копий для удаления
     * @return true, если удаление произошло, иначе false
     */
    public boolean removeFigure(Figure figure, int copies) {
        if (figure == null || copies <= 0) {
            return false;
        }
        int count = bag.getCount(figure);
        if (count > 0) {
            int toRemove = Math.min(count, copies);
            bag.remove(figure, toRemove);
            return true;
        }
        return false;
    }

    /**
     * Возвращает количество копий данной Figure, имеющееся в FigureBag.
     *
     * @param figure фигура для подсчета
     * @return количество копий
     */
    public int getFigureCopies(Figure figure) {
        if (figure == null) {
            return 0;
        }
        return bag.getCount(figure);
    }

    /**
     * Возвращает общее количество фигур в FigureBag (с учетом копий).
     *
     * @return общее количество фигур
     */
    public int size() {
        return bag.size();
    }

    /**
     * Возвращает количество уникальных типов фигур в FigureBag.
     *
     * @return количество уникальных фигур
     */
    public int uniqueFiguresCount() {
        return bag.uniqueSet().size();
    }

    /**
     * Очищает FigureBag.
     */
    public void clear() {
        bag.clear();
    }

    /**
     * Проверяет, пуст ли FigureBag.
     *
     * @return true, если пуст, иначе false
     */
    public boolean isEmpty() {
        return bag.isEmpty();
    }

    /**
     * Возвращает Bag для низкоуровневых операций.
     *
     * @return Bag с фигурами
     */
    public Bag<Figure> getBag() {
        return bag;
    }
}