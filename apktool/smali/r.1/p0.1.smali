.class public final Lr/p0;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LJ/c0;


# direct methods
.method public synthetic constructor <init>(LJ/c0;I)V
    .locals 0

    iput p2, p0, Lr/p0;->e:I

    iput-object p1, p0, Lr/p0;->f:LJ/c0;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, Lq2/y;->a:Lq2/y;

    iget-object v1, p0, Lr/p0;->f:LJ/c0;

    iget v2, p0, Lr/p0;->e:I

    packed-switch v2, :pswitch_data_0

    check-cast p1, Lb0/c;

    iget-wide v2, p1, Lb0/c;->a:J

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LD2/c;

    new-instance v1, Lb0/c;

    invoke-direct {v1, v2, v3}, Lb0/c;-><init>(J)V

    invoke-interface {p1, v1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0

    :pswitch_0
    check-cast p1, Ljava/util/List;

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v1, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    :goto_0
    return-object v0

    :pswitch_1
    check-cast p1, LB/f;

    iget-boolean v2, p1, LB/f;->c:Z

    if-eqz v2, :cond_1

    iget-object p1, p1, LB/f;->b:LD0/g;

    goto :goto_1

    :cond_1
    iget-object p1, p1, LB/f;->a:LD0/g;

    :goto_1
    invoke-interface {v1, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v0

    :pswitch_2
    check-cast p1, Landroid/content/res/Configuration;

    new-instance v2, Landroid/content/res/Configuration;

    invoke-direct {v2, p1}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    sget-object p1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:LJ/z;

    invoke-interface {v1, v2}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v0

    :pswitch_3
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LD2/c;

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    invoke-interface {v0, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Float;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
