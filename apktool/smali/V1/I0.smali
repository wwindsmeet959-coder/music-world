.class public final synthetic LV1/I0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Z

.field public final synthetic i:LV/q;

.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Li0/f;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/a;ZLV/q;I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LV1/I0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/I0;->k:Ljava/lang/Object;

    iput-object p2, p0, LV1/I0;->e:Ljava/lang/String;

    iput-object p3, p0, LV1/I0;->f:Ljava/lang/String;

    iput-object p4, p0, LV1/I0;->g:Ljava/lang/String;

    iput-object p5, p0, LV1/I0;->l:Ljava/lang/Object;

    iput-boolean p6, p0, LV1/I0;->h:Z

    iput-object p7, p0, LV1/I0;->i:LV/q;

    iput p8, p0, LV1/I0;->j:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LV/q;I)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, LV1/I0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/I0;->e:Ljava/lang/String;

    iput-object p2, p0, LV1/I0;->f:Ljava/lang/String;

    iput-object p3, p0, LV1/I0;->g:Ljava/lang/String;

    iput-object p4, p0, LV1/I0;->k:Ljava/lang/Object;

    iput-boolean p5, p0, LV1/I0;->h:Z

    iput-object p6, p0, LV1/I0;->l:Ljava/lang/Object;

    iput-object p7, p0, LV1/I0;->i:LV/q;

    iput p8, p0, LV1/I0;->j:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    iget v0, p0, LV1/I0;->d:I

    packed-switch v0, :pswitch_data_0

    move-object v8, p1

    check-cast v8, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/I0;->j:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v9

    iget-object p1, p0, LV1/I0;->k:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Li0/f;

    iget-object v2, p0, LV1/I0;->e:Ljava/lang/String;

    iget-boolean v6, p0, LV1/I0;->h:Z

    iget-object v7, p0, LV1/I0;->i:LV/q;

    iget-object v3, p0, LV1/I0;->f:Ljava/lang/String;

    iget-object v4, p0, LV1/I0;->g:Ljava/lang/String;

    iget-object p1, p0, LV1/I0;->l:Ljava/lang/Object;

    move-object v5, p1

    check-cast v5, LD2/a;

    invoke-static/range {v1 .. v9}, La/a;->N(Li0/f;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/a;ZLV/q;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    move-object v7, p1

    check-cast v7, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/I0;->j:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v8

    iget-object p1, p0, LV1/I0;->l:Ljava/lang/Object;

    move-object v5, p1

    check-cast v5, Ljava/lang/String;

    iget-object v6, p0, LV1/I0;->i:LV/q;

    iget-object v0, p0, LV1/I0;->e:Ljava/lang/String;

    iget-object v1, p0, LV1/I0;->f:Ljava/lang/String;

    iget-object v2, p0, LV1/I0;->g:Ljava/lang/String;

    iget-object p1, p0, LV1/I0;->k:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, Ljava/lang/String;

    iget-boolean v4, p0, LV1/I0;->h:Z

    invoke-static/range {v0 .. v8}, Lp3/l;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LV/q;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
