import axios from "axios";

const initProducts = [
  {
    id: 1,
    name: "Product 1",
    description: "This is product 1",
    price: 100,
  },
  {
    id: 2,
    name: "Product 2",
    description: "This is product 2",
    price: 200,
  },
];

const baseUrl = "http://localhost:8080/products";

export const listProduct = () => {
  return initProducts;
};

export const findAll = async () => {
  try {
    const response = await axios.get(baseUrl);
    return response;
  } catch (error) {
    console.log(error);
  }
  return null;
};

export const create = async ({ name, description, price }) => {
  try {
    const response = await axios.post(baseUrl, {
      name,
      description,
      price
    });
    return response;
  } catch (error) {
    console.log(error);
  }
  return null;
};

export const update = async ({ id, name, description, price }) => {
  try {
    const response = await axios.put(`${baseUrl}/${id}`, {
      name,
      description,
      price
    });
    return response;
  } catch (error) {
    console.log(error);
  }
  return undefined;
};

export const remove = async (id) => {
    try {
       await axios.delete(`${baseUrl}/${id}`);
        // return response;
    } catch (error) {
        console.log(error);
    }
};