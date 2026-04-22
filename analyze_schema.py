import json

def parse():
    with open("schema_dump.json", "r", encoding="utf-8") as f:
        data = json.load(f)

    tables = {}
    current_table = None

    for sheet_name, sheet_data in data.items():
        if sheet_name in ["Demo", "listBang"]:
            continue
            
        rows = sheet_data["data"]
        for row in rows:
            keys = list(row.keys())
            col0 = str(row[keys[0]]).strip() if row[keys[0]] is not None else ""
            col1 = str(row[keys[1]]).strip() if row[keys[1]] is not None else ""
            col2 = str(row[keys[2]]).strip() if row[keys[2]] is not None else ""
            col3 = str(row[keys[3]]).strip() if row[keys[3]] is not None else ""
            
            if col0.startswith("Bảng "):
                current_table = col0.replace("Bảng ", "").strip()
                tables[current_table] = []
            elif current_table and str(col0).isdigit():
                # This is a column definition
                field_name = col1
                data_type = col2
                description = col3
                
                if field_name:
                    tables[current_table].append({
                        "name": field_name,
                        "type": data_type,
                        "description": description
                    })

    # Generate markdown
    with open("schema_summary.md", "w", encoding="utf-8") as out:
        out.write("# Database Schema Summary\n\n")
        out.write(f"Total Tables: {len(tables)}\n\n")
        
        for table, columns in tables.items():
            out.write(f"## {table}\n")
            for col in columns:
                out.write(f"- `{col['name']}` ({col['type']}): {col['description']}\n")
            out.write("\n")

if __name__ == "__main__":
    parse()
