/**
 */
package roboML;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>If</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link roboML.If#getBloc <em>Bloc</em>}</li>
 *   <li>{@link roboML.If#getThenPart <em>Then Part</em>}</li>
 * </ul>
 *
 * @see roboML.RoboMLPackage#getIf()
 * @model
 * @generated
 */
public interface If extends ControlStructure {
	/**
	 * Returns the value of the '<em><b>Bloc</b></em>' containment reference list.
	 * The list contents are of type {@link roboML.Bloc}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Bloc</em>' containment reference list.
	 * @see roboML.RoboMLPackage#getIf_Bloc()
	 * @model containment="true"
	 * @generated
	 */
	EList<Bloc> getBloc();

	/**
	 * Returns the value of the '<em><b>Then Part</b></em>' containment reference list.
	 * The list contents are of type {@link roboML.Bloc}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Then Part</em>' containment reference list.
	 * @see roboML.RoboMLPackage#getIf_ThenPart()
	 * @model containment="true"
	 * @generated
	 */
	EList<Bloc> getThenPart();

} // If
