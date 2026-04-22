import pandas as pd
import json

file_path = "Phân tích các bảng dữ liệu_ReviewFinal_ok.xlsx"
xls = pd.ExcelFile(file_path)

schema = {}

for sheet_name in xls.sheet_names:
    df = pd.read_excel(xls, sheet_name=sheet_name)
    schema[sheet_name] = {
        "columns": df.columns.tolist(),
        "data": df.head(100).fillna("").to_dict(orient="records")
    }

with open("schema_dump.json", "w", encoding="utf-8") as f:
    json.dump(schema, f, ensure_ascii=False, indent=2)

print(f"Extracted {len(xls.sheet_names)} sheets successfully.")
