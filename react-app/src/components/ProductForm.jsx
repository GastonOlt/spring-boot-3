import { useEffect, useState } from "react";

const initialForm = {
  id: 0,
  name: "",
  description: "",
  price: '',
};

export const ProductForm = ({handlerAdd, productSelected}) => {
  const [form, setForm] = useState(initialForm);

  const { id, name, description, price } = form;

  useEffect(()=>{
    setForm(productSelected)
  }, [productSelected]);

  return (
    <form onSubmit={(event)=> {
      event.preventDefault();

      if(!name || !description || !price) {
        alert("Please fill in all fields.");
        return;
      }
      // console.log("Form submitted:", form);
      handlerAdd(form); // Call the handler to add the product
      setForm(initialForm); // Reset the form after submission

    }}>

      <div>
        <input
          type="text"
          placeholder="Name"
          className="form-control my-3 w-75"
          value={name}
          onChange={(e) =>setForm({
              ...form,
              name: e.target.value,
            })
          }
        />
      </div>
      <div>
        <input
          type="text"
          placeholder="Description"
          className="form-control my-3 w-75"
          value={description}
          onChange={(e) =>setForm({
              ...form,
              description: e.target.value,
            })
          }
        />
      <div>
        <input
          type="number"
          placeholder="Price"
          className="form-control my-3 w-75"
          value={price}
          onChange={(e) =>setForm({
              ...form,
              price: e.target.value,
            })
          }
        />
      </div>
      </div>
      <div>
        <button type="submit" className="btn btn-primary">
          {id>0 ? "Update Product" : "Create Product"}
          </button>
      </div>
    </form>
  );
};
