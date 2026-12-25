.class public final synthetic LV1/D3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LJ/c0;

.field public final synthetic f:LV1/S2;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LJ/c0;LJ/c0;LV1/S2;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LV1/D3;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/D3;->e:LJ/c0;

    iput-object p2, p0, LV1/D3;->g:Ljava/lang/Object;

    iput-object p3, p0, LV1/D3;->f:LV1/S2;

    return-void
.end method

.method public synthetic constructor <init>(LJ/c0;LV1/S2;La0/h;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LV1/D3;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/D3;->e:LJ/c0;

    iput-object p2, p0, LV1/D3;->f:LV1/S2;

    iput-object p3, p0, LV1/D3;->g:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, LV1/D3;->d:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ly/Y;

    const-string v0, "$this$KeyboardActions"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p1, p0, LV1/D3;->e:LJ/c0;

    invoke-interface {p1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iget-object v1, p0, LV1/D3;->f:LV1/S2;

    iget-object v2, p0, LV1/D3;->g:Ljava/lang/Object;

    check-cast v2, La0/h;

    invoke-static {v1, v2, p1, v0}, LV1/V3;->c(LV1/S2;La0/h;LJ/c0;Ljava/lang/String;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, LJ/J;

    const-string v0, "$this$DisposableEffect"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance p1, LS/g;

    iget-object v0, p0, LV1/D3;->e:LJ/c0;

    iget-object v1, p0, LV1/D3;->g:Ljava/lang/Object;

    check-cast v1, LJ/c0;

    iget-object v2, p0, LV1/D3;->f:LV1/S2;

    const/4 v3, 0x1

    invoke-direct {p1, v0, v1, v2, v3}, LS/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
