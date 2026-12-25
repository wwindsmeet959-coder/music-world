.class public final synthetic LV1/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:I

.field public final synthetic h:I

.field public final synthetic i:Ljava/lang/Object;

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Lq2/e;


# direct methods
.method public synthetic constructor <init>(Li0/f;Ljava/lang/String;Ljava/lang/String;Lc0/u;LD2/a;II)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LV1/x;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/x;->i:Ljava/lang/Object;

    iput-object p2, p0, LV1/x;->e:Ljava/lang/String;

    iput-object p3, p0, LV1/x;->f:Ljava/lang/String;

    iput-object p4, p0, LV1/x;->j:Ljava/lang/Object;

    iput-object p5, p0, LV1/x;->k:Lq2/e;

    iput p6, p0, LV1/x;->g:I

    iput p7, p0, LV1/x;->h:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Lq2/e;III)V
    .locals 0

    .line 2
    iput p8, p0, LV1/x;->d:I

    iput-object p1, p0, LV1/x;->e:Ljava/lang/String;

    iput-object p2, p0, LV1/x;->f:Ljava/lang/String;

    iput-object p3, p0, LV1/x;->i:Ljava/lang/Object;

    iput-object p4, p0, LV1/x;->j:Ljava/lang/Object;

    iput-object p5, p0, LV1/x;->k:Lq2/e;

    iput p6, p0, LV1/x;->g:I

    iput p7, p0, LV1/x;->h:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iget v0, p0, LV1/x;->d:I

    packed-switch v0, :pswitch_data_0

    move-object v6, p1

    check-cast v6, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/x;->g:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v7

    iget-object v2, p0, LV1/x;->f:Ljava/lang/String;

    iget-object p1, p0, LV1/x;->k:Lq2/e;

    move-object v5, p1

    check-cast v5, LD2/a;

    iget v8, p0, LV1/x;->h:I

    iget-object v1, p0, LV1/x;->e:Ljava/lang/String;

    iget-object p1, p0, LV1/x;->i:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, LV/q;

    iget-object p1, p0, LV1/x;->j:Ljava/lang/Object;

    move-object v4, p1

    check-cast v4, Ljava/lang/String;

    invoke-static/range {v1 .. v8}, LV1/C0;->r(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;LJ/p;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    move-object v5, p1

    check-cast v5, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/x;->g:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v6

    iget-object v1, p0, LV1/x;->f:Ljava/lang/String;

    iget-object p1, p0, LV1/x;->k:Lq2/e;

    move-object v4, p1

    check-cast v4, LD2/e;

    iget v7, p0, LV1/x;->h:I

    iget-object v0, p0, LV1/x;->e:Ljava/lang/String;

    iget-object p1, p0, LV1/x;->i:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, Ljava/lang/String;

    iget-object p1, p0, LV1/x;->j:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, LV/q;

    invoke-static/range {v0 .. v7}, LV1/C0;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV/q;LD2/e;LJ/p;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    move-object v5, p1

    check-cast v5, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/x;->g:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v6

    iget-object p1, p0, LV1/x;->i:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, Li0/f;

    iget-object v1, p0, LV1/x;->e:Ljava/lang/String;

    iget-object p1, p0, LV1/x;->k:Lq2/e;

    move-object v4, p1

    check-cast v4, LD2/a;

    iget v7, p0, LV1/x;->h:I

    iget-object v2, p0, LV1/x;->f:Ljava/lang/String;

    iget-object p1, p0, LV1/x;->j:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, Lc0/u;

    invoke-static/range {v0 .. v7}, Landroid/support/v4/media/session/b;->m(Li0/f;Ljava/lang/String;Ljava/lang/String;Lc0/u;LD2/a;LJ/p;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
