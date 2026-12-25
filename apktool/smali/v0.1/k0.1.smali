.class public final Lv0/k0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnDragListener;
.implements LY/a;


# instance fields
.field public final a:LY/e;

.field public final b:Ll/f;

.field public final c:Landroidx/compose/ui/platform/DragAndDropModifierOnDragListener$modifier$1;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LY/e;

    invoke-direct {v0}, LV/p;-><init>()V

    iput-object v0, p0, Lv0/k0;->a:LY/e;

    new-instance v0, Ll/f;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ll/f;-><init>(I)V

    iput-object v0, p0, Lv0/k0;->b:Ll/f;

    new-instance v0, Landroidx/compose/ui/platform/DragAndDropModifierOnDragListener$modifier$1;

    invoke-direct {v0, p0}, Landroidx/compose/ui/platform/DragAndDropModifierOnDragListener$modifier$1;-><init>(Lv0/k0;)V

    iput-object v0, p0, Lv0/k0;->c:Landroidx/compose/ui/platform/DragAndDropModifierOnDragListener$modifier$1;

    return-void
.end method


# virtual methods
.method public final onDrag(Landroid/view/View;Landroid/view/DragEvent;)Z
    .locals 4

    new-instance p1, LA/G;

    const/16 v0, 0x11

    invoke-direct {p1, v0, p2}, LA/G;-><init>(ILjava/lang/Object;)V

    invoke-virtual {p2}, Landroid/view/DragEvent;->getAction()I

    move-result p2

    iget-object v0, p0, Lv0/k0;->a:LY/e;

    sget-object v1, Lu0/o0;->d:Lu0/o0;

    const/4 v2, 0x0

    packed-switch p2, :pswitch_data_0

    goto :goto_2

    :pswitch_0
    invoke-virtual {v0, p1}, LY/e;->K0(LA/G;)V

    goto :goto_2

    :pswitch_1
    invoke-virtual {v0, p1}, LY/e;->J0(LA/G;)V

    goto :goto_2

    :pswitch_2
    new-instance p1, LY/d;

    const/4 p2, 0x1

    invoke-direct {p1, p2}, LE2/m;-><init>(I)V

    invoke-virtual {p1, v0}, LY/d;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    if-eq p2, v1, :cond_0

    goto :goto_2

    :cond_0
    invoke-static {v0, p1}, Lu0/f;->z(Lu0/p0;LD2/c;)V

    goto :goto_2

    :pswitch_3
    invoke-virtual {v0, p1}, LY/e;->I0(LA/G;)Z

    move-result v2

    goto :goto_2

    :pswitch_4
    invoke-virtual {v0, p1}, LY/e;->L0(LA/G;)V

    goto :goto_2

    :pswitch_5
    new-instance p2, LE2/s;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    new-instance v2, LY/c;

    invoke-direct {v2, p1, v0, p2}, LY/c;-><init>(LA/G;LY/e;LE2/s;)V

    invoke-virtual {v2, v0}, LY/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {v0, v2}, Lu0/f;->z(Lu0/p0;LD2/c;)V

    :goto_0
    iget-boolean v2, p2, LE2/s;->d:Z

    iget-object p2, p0, Lv0/k0;->b:Ll/f;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Ll/a;

    invoke-direct {v0, p2}, Ll/a;-><init>(Ll/f;)V

    :goto_1
    invoke-virtual {v0}, Ll/a;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_2

    invoke-virtual {v0}, Ll/a;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LY/e;

    invoke-virtual {p2, p1}, LY/e;->M0(LA/G;)V

    goto :goto_1

    :cond_2
    :goto_2
    return v2

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
