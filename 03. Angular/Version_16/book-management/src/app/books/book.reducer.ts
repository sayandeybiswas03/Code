import { createReducer, on } from "@ngrx/store";
import { AddBook, RemoveBook } from "./book.actions";
import { Book } from "../models/book";

export const initialState: ReadonlyArray<Book> = [];
export const bookReducer = createReducer(
    initialState,
    on(AddBook, (state, {id, title, author}) => {
        return [...state, {id, title, author}];
    }),
    on(RemoveBook, (state, {bookId}) => {
        return state.filter(book => book.id !== bookId);
    })
);