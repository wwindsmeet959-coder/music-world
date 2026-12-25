.class public LQ2/B;
.super LQ2/a;
.source "SourceFile"


# instance fields
.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Lu2/i;ZI)V
    .locals 0

    iput p3, p0, LQ2/B;->g:I

    invoke-direct {p0, p1, p2}, LQ2/a;-><init>(Lu2/i;Z)V

    return-void
.end method


# virtual methods
.method public L(Ljava/lang/Throwable;)Z
    .locals 1

    iget v0, p0, LQ2/B;->g:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, LQ2/f0;->L(Ljava/lang/Throwable;)Z

    move-result p1

    return p1

    :pswitch_0
    iget-object v0, p0, LQ2/a;->f:Lu2/i;

    invoke-static {p1, v0}, LQ2/y;->l(Ljava/lang/Throwable;Lu2/i;)V

    const/4 p1, 0x1

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
