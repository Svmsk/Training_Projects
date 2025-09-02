import tkinter as tk
from tkinter import messagebox
from backend import db
from analytics import insights

db.init_db()

def add_expense_ui():
    category = category_entry.get()
    amount = amount_entry.get()
    date = date_entry.get()

    if not category or not amount or not date:
        messagebox.showerror("Error", "All fields required")
        return

    try:
        db.add_expense(category, float(amount), date)
        messagebox.showinfo("Success", "Expense added!")
    except Exception as e:
        messagebox.showerror("Error", str(e))

def show_expenses_ui():
    expenses = db.get_expenses()
    text.delete(1.0, tk.END)
    for exp in expenses:
        text.insert(tk.END, f"{exp}\n")

def category_chart():
    insights.show_category_breakdown()

def monthly_chart():
    insights.show_monthly_trends()

def ai_prediction():
    result = insights.predict_next_month()
    messagebox.showinfo("Prediction", result)

# GUI
root = tk.Tk()
root.title("Expense Tracker AI")

tk.Label(root, text="Category").grid(row=0, column=0)
category_entry = tk.Entry(root)
category_entry.grid(row=0, column=1)

tk.Label(root, text="Amount").grid(row=1, column=0)
amount_entry = tk.Entry(root)
amount_entry.grid(row=1, column=1)

tk.Label(root, text="Date (YYYY-MM-DD)").grid(row=2, column=0)
date_entry = tk.Entry(root)
date_entry.grid(row=2, column=1)

tk.Button(root, text="Add Expense", command=add_expense_ui).grid(row=3, column=0, columnspan=2)

tk.Button(root, text="Show Expenses", command=show_expenses_ui).grid(row=4, column=0, columnspan=2)
tk.Button(root, text="Category Breakdown", command=category_chart).grid(row=5, column=0, columnspan=2)
tk.Button(root, text="Monthly Trends", command=monthly_chart).grid(row=6, column=0, columnspan=2)
tk.Button(root, text="AI Prediction", command=ai_prediction).grid(row=7, column=0, columnspan=2)

text = tk.Text(root, height=10, width=40)
text.grid(row=8, column=0, columnspan=2)

root.mainloop()
