.class public final synthetic LV1/X0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/util/List;

.field public final synthetic f:LV1/j4;

.field public final synthetic g:LV1/S2;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;LV1/j4;LV1/S2;I)V
    .locals 0

    iput p4, p0, LV1/X0;->d:I

    iput-object p1, p0, LV1/X0;->e:Ljava/util/List;

    iput-object p2, p0, LV1/X0;->f:LV1/j4;

    iput-object p3, p0, LV1/X0;->g:LV1/S2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LV1/X0;->d:I

    check-cast p1, Lu/g;

    packed-switch v0, :pswitch_data_0

    const-string v0, "$this$LazyRow"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LV1/X0;->e:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    new-instance v2, LI1/b;

    const/4 v3, 0x3

    invoke-direct {v2, v3, v0}, LI1/b;-><init>(ILjava/lang/Object;)V

    new-instance v3, LV1/b1;

    iget-object v4, p0, LV1/X0;->f:LV1/j4;

    iget-object v5, p0, LV1/X0;->g:LV1/S2;

    invoke-direct {v3, v0, v4, v5}, LV1/b1;-><init>(Ljava/util/List;LV1/j4;LV1/S2;)V

    new-instance v0, LR/a;

    const v4, 0x32f3d328

    const/4 v5, 0x1

    invoke-direct {v0, v4, v5, v3}, LR/a;-><init>(IZLq2/e;)V

    sget-object v3, Lu/n;->g:Lu/n;

    invoke-virtual {p1, v1, v2, v3, v0}, Lu/g;->a(ILD2/c;LD2/c;LR/a;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    const-string v0, "$this$LazyRow"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, LG1/c;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, LG1/c;-><init>(I)V

    iget-object v1, p0, LV1/X0;->e:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    new-instance v3, LA/w;

    const/16 v4, 0xb

    invoke-direct {v3, v0, v1, v4}, LA/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    new-instance v0, LV1/e1;

    const/4 v4, 0x0

    invoke-direct {v0, v1, v4}, LV1/e1;-><init>(Ljava/util/List;I)V

    new-instance v4, LV1/f1;

    iget-object v5, p0, LV1/X0;->f:LV1/j4;

    iget-object v6, p0, LV1/X0;->g:LV1/S2;

    invoke-direct {v4, v1, v5, v6}, LV1/f1;-><init>(Ljava/util/List;LV1/j4;LV1/S2;)V

    new-instance v1, LR/a;

    const v5, -0x25b7f321

    const/4 v6, 0x1

    invoke-direct {v1, v5, v6, v4}, LR/a;-><init>(IZLq2/e;)V

    invoke-virtual {p1, v2, v3, v0, v1}, Lu/g;->a(ILD2/c;LD2/c;LR/a;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
