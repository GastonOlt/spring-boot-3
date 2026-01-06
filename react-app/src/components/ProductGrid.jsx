import { ProductDetails } from "./ProductDetails"

export const ProductGrid = ({ handlerRemove, products = [], handlerProductSelected }) => {
    return(
           <table className="table table-hover">
            <thead>
            <tr>
                <th>Name</th>
                <th>Description</th>
                <th>Price</th>
                <th>Update</th>
                <th>Remove</th> 
            </tr>
            </thead>

            <tbody>
            {products.map((product) => {
              return<ProductDetails product={product} key={product.name} handlerProductSelected={handlerProductSelected} handlerRemove={handlerRemove}  />
            })}
            </tbody>
        </table>
    )
}