/**
 */
package roboML.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import roboML.BinaryExp;
import roboML.Expression;
import roboML.RoboMLPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Binary Exp</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link roboML.impl.BinaryExpImpl#getLhs <em>Lhs</em>}</li>
 *   <li>{@link roboML.impl.BinaryExpImpl#getRhs <em>Rhs</em>}</li>
 * </ul>
 *
 * @generated
 */
public class BinaryExpImpl extends ExpressionImpl implements BinaryExp {
	/**
	 * The cached value of the '{@link #getLhs() <em>Lhs</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLhs()
	 * @generated
	 * @ordered
	 */
	protected EList<Expression> lhs;

	/**
	 * The cached value of the '{@link #getRhs() <em>Rhs</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRhs()
	 * @generated
	 * @ordered
	 */
	protected EList<Expression> rhs;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected BinaryExpImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return RoboMLPackage.Literals.BINARY_EXP;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Expression> getLhs() {
		if (lhs == null) {
			lhs = new EObjectContainmentEList<Expression>(Expression.class, this, RoboMLPackage.BINARY_EXP__LHS);
		}
		return lhs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Expression> getRhs() {
		if (rhs == null) {
			rhs = new EObjectContainmentEList<Expression>(Expression.class, this, RoboMLPackage.BINARY_EXP__RHS);
		}
		return rhs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case RoboMLPackage.BINARY_EXP__LHS:
			return ((InternalEList<?>) getLhs()).basicRemove(otherEnd, msgs);
		case RoboMLPackage.BINARY_EXP__RHS:
			return ((InternalEList<?>) getRhs()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case RoboMLPackage.BINARY_EXP__LHS:
			return getLhs();
		case RoboMLPackage.BINARY_EXP__RHS:
			return getRhs();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case RoboMLPackage.BINARY_EXP__LHS:
			getLhs().clear();
			getLhs().addAll((Collection<? extends Expression>) newValue);
			return;
		case RoboMLPackage.BINARY_EXP__RHS:
			getRhs().clear();
			getRhs().addAll((Collection<? extends Expression>) newValue);
			return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
		case RoboMLPackage.BINARY_EXP__LHS:
			getLhs().clear();
			return;
		case RoboMLPackage.BINARY_EXP__RHS:
			getRhs().clear();
			return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
		case RoboMLPackage.BINARY_EXP__LHS:
			return lhs != null && !lhs.isEmpty();
		case RoboMLPackage.BINARY_EXP__RHS:
			return rhs != null && !rhs.isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //BinaryExpImpl
