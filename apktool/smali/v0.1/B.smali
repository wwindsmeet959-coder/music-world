.class public final Lv0/B;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lv0/D;


# direct methods
.method public synthetic constructor <init>(Lv0/D;I)V
    .locals 0

    iput p2, p0, Lv0/B;->e:I

    iput-object p1, p0, Lv0/B;->f:Lv0/D;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, Lv0/B;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lv0/F0;

    iget-object v0, p0, Lv0/B;->f:Lv0/D;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, p1, Lv0/F0;->e:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, v0, Lv0/D;->d:Lv0/t;

    invoke-virtual {v1}, Lv0/t;->getSnapshotObserver()Lu0/h0;

    move-result-object v1

    new-instance v2, LC/c0;

    const/16 v3, 0xb

    invoke-direct {v2, p1, v0, v3}, LC/c0;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    iget-object v0, v0, Lv0/D;->M:Lv0/B;

    invoke-virtual {v1, p1, v0, v2}, Lu0/h0;->a(Lu0/g0;LD2/c;LD2/a;)V

    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, Landroid/view/accessibility/AccessibilityEvent;

    iget-object v0, p0, Lv0/B;->f:Lv0/D;

    iget-object v1, v0, Lv0/D;->d:Lv0/t;

    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    iget-object v0, v0, Lv0/D;->d:Lv0/t;

    invoke-interface {v1, v0, p1}, Landroid/view/ViewParent;->requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
