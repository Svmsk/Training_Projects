import pandas as pd
import matplotlib.pyplot as plt
import sqlite3
from sklearn.linear_model import LinearRegression
import numpy as np

DB_NAME = "expenses.db"

def load_data():
    conn = sqlite3.connect(DB_NAME)
    df = pd.read_sql("SELECT * FROM expenses", conn)
    conn.close()
    return df

def show_category_breakdown():
    df = load_data()
    if df.empty:
        print("No data yet!")
        return
    summary = df.groupby("category")["amount"].sum()
    summary.plot(kind="bar", title="Category Breakdown")
    plt.ylabel("Total Spent")
    plt.show()

def show_monthly_trends():
    df = load_data()
    if df.empty:
        print("No data yet!")
        return
    df["date"] = pd.to_datetime(df["date"])
    monthly = df.groupby(df["date"].dt.to_period("M"))["amount"].sum()
    monthly.plot(kind="line", marker="o", title="Monthly Expense Trends")
    plt.ylabel("Total Spent")
    plt.show()

def predict_next_month():
    df = load_data()
    if df.empty:
        return "Not enough data to predict."
    df["date"] = pd.to_datetime(df["date"])
    monthly = df.groupby(df["date"].dt.to_period("M"))["amount"].sum().reset_index()
    monthly["month_num"] = range(1, len(monthly) + 1)

    X = monthly[["month_num"]]
    y = monthly["amount"]

    model = LinearRegression()
    model.fit(X, y)

    next_month = np.array([[len(monthly) + 1]])
    prediction = model.predict(next_month)[0]
    return f"Predicted expense for next month: ₹{prediction:.2f}"
