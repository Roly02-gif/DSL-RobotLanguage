/**
 */
package roboML.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import roboML.Assignation;
import roboML.Expression;
import roboML.RoboMLPackage;
import roboML.Variable;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Assignation</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link roboML.impl.AssignationImpl#getLeftPart <em>Left Part</em>}</li>
 *   <li>{@link roboML.impl.AssignationImpl#getRightPart <em>Right Part</em>}</li>
 * </ul>
 *
 * @generated
 */
public class AssignationImpl extends StatementImpl implements Assignation {
	/**
	 * The cached value of the '{@link #getLeftPart() <em>Left Part</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLeftPart()
	 * @generated
	 * @ordered
	 */
	protected Variable leftPart;

	/**
	 * The cached value of the '{@link #getRightPart() <em>Right Part</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRightPart()
	 * @generated
	 * @ordered
	 */
	protected EList<Expression> rightPart;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AssignationImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return RoboMLPackage.Literals.ASSIGNATION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Variable getLeftPart() {
		return leftPart;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetLeftPart(Variable newLeftPart, NotificationChain msgs) {
		Variable oldLeftPart = leftPart;
		leftPart = newLeftPart;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					RoboMLPackage.ASSIGNATION__LEFT_PART, oldLeftPart, newLeftPart);
			if (msgs == null)
				msgs = notification;
			else
				msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setLeftPart(Variable newLeftPart) {
		if (newLeftPart != leftPart) {
			NotificationChain msgs = null;
			if (leftPart != null)
				msgs = ((InternalEObject) leftPart).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - RoboMLPackage.ASSIGNATION__LEFT_PART, null, msgs);
			if (newLeftPart != null)
				msgs = ((InternalEObject) newLeftPart).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - RoboMLPackage.ASSIGNATION__LEFT_PART, null, msgs);
			msgs = basicSetLeftPart(newLeftPart, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, RoboMLPackage.ASSIGNATION__LEFT_PART, newLeftPart,
					newLeftPart));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Expression> getRightPart() {
		if (rightPart == null) {
			rightPart = new EObjectContainmentEList<Expression>(Expression.class, this,
					RoboMLPackage.ASSIGNATION__RIGHT_PART);
		}
		return rightPart;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case RoboMLPackage.ASSIGNATION__LEFT_PART:
			return basicSetLeftPart(null, msgs);
		case RoboMLPackage.ASSIGNATION__RIGHT_PART:
			return ((InternalEList<?>) getRightPart()).basicRemove(otherEnd, msgs);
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
		case RoboMLPackage.ASSIGNATION__LEFT_PART:
			return getLeftPart();
		case RoboMLPackage.ASSIGNATION__RIGHT_PART:
			return getRightPart();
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
		case RoboMLPackage.ASSIGNATION__LEFT_PART:
			setLeftPart((Variable) newValue);
			return;
		case RoboMLPackage.ASSIGNATION__RIGHT_PART:
			getRightPart().clear();
			getRightPart().addAll((Collection<? extends Expression>) newValue);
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
		case RoboMLPackage.ASSIGNATION__LEFT_PART:
			setLeftPart((Variable) null);
			return;
		case RoboMLPackage.ASSIGNATION__RIGHT_PART:
			getRightPart().clear();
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
		case RoboMLPackage.ASSIGNATION__LEFT_PART:
			return leftPart != null;
		case RoboMLPackage.ASSIGNATION__RIGHT_PART:
			return rightPart != null && !rightPart.isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //AssignationImpl
