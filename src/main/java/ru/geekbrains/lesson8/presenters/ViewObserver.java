package ru.geekbrains.lesson8.presenters;

import java.util.Date;
//наблюдатель презентер
public interface ViewObserver {
    /**
     * Произошло событие, пользователь нажал на кнопку резерва столика
     *
     * @param orderDate   дата резерва
     * @param tableNo номер столика
     * @param name имя клиента
     */
    void onReservationTable(Date orderDate, int tableNo, String name);

    /**
     * Произошло событие изменения брони столика
     *
     * @param oldReservation  предыдущий номер брони
     * @param reservationDate новая дата брони
     * @param tableNo     новый номер столика
     * @param name    имя клиента
     */
    void onUpdateReservationTable(int oldReservation, Date reservationDate, int tableNo, String name);
}
//onUpdateReservetionTable  changeReservationTable . есть и такой метод  onReservetionTable   ?