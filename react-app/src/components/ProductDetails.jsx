export const ProductDetails = ({ handlerRemove, product = {} ,handlerProductSelected}) => {
    return(
        <tr>
            <td>{product.name}</td>
            <td>{product.description}</td>
            <td>{product.price}</td>
            <td>
                <button className="btn btn-secondary btn-sm" onClick={() => handlerProductSelected(product)}>Update</button>
            </td>
            <td>
                <button className="btn btn-danger btn-sm" onClick={() => handlerRemove(product.id)}>Remove</button>
            </td>
        </tr>
    )
}