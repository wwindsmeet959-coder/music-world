.class public final synthetic LS0/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/window/OnBackInvokedCallback;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LD2/a;


# direct methods
.method public synthetic constructor <init>(LD2/a;I)V
    .locals 0

    iput p2, p0, LS0/l;->a:I

    iput-object p1, p0, LS0/l;->b:LD2/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onBackInvoked()V
    .locals 2

    iget v0, p0, LS0/l;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LS0/l;->b:LD2/a;

    const-string v1, "$onBackInvoked"

    invoke-static {v1, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    return-void

    :pswitch_0
    iget-object v0, p0, LS0/l;->b:LD2/a;

    if-eqz v0, :cond_0

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    :cond_0
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
