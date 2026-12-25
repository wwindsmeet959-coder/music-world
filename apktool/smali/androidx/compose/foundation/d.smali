.class public abstract Landroidx/compose/foundation/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LJ/Y0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, Lp/b0;->f:Lp/b0;

    new-instance v1, LJ/Y0;

    invoke-direct {v1, v0}, LJ/p0;-><init>(LD2/a;)V

    sput-object v1, Landroidx/compose/foundation/d;->a:LJ/Y0;

    return-void
.end method

.method public static final a(Ls/i;Lp/Z;)LV/q;
    .locals 3

    sget-object v0, LV/n;->a:LV/n;

    if-nez p1, :cond_0

    return-object v0

    :cond_0
    instance-of v1, p1, Lp/e0;

    if-eqz v1, :cond_1

    new-instance v0, Landroidx/compose/foundation/IndicationModifierElement;

    check-cast p1, Lp/e0;

    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/IndicationModifierElement;-><init>(Ls/i;Lp/e0;)V

    return-object v0

    :cond_1
    new-instance v1, LC/H;

    const/4 v2, 0x2

    invoke-direct {v1, p1, p0, v2}, LC/H;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {v0, v1}, LV/a;->b(LV/q;LD2/f;)LV/q;

    move-result-object p0

    return-object p0
.end method
