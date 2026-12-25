.class public final synthetic LV1/c0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Li0/f;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Z

.field public final synthetic h:Lc0/u;

.field public final synthetic i:LD2/a;

.field public final synthetic j:I

.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Li0/f;Ljava/lang/String;Li0/f;ZLc0/u;LD2/a;II)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LV1/c0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/c0;->e:Li0/f;

    iput-object p2, p0, LV1/c0;->f:Ljava/lang/String;

    iput-object p3, p0, LV1/c0;->l:Ljava/lang/Object;

    iput-boolean p4, p0, LV1/c0;->g:Z

    iput-object p5, p0, LV1/c0;->h:Lc0/u;

    iput-object p6, p0, LV1/c0;->i:LD2/a;

    iput p7, p0, LV1/c0;->j:I

    iput p8, p0, LV1/c0;->k:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;LD2/a;LV/q;Li0/f;Lc0/u;ZII)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, LV1/c0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/c0;->f:Ljava/lang/String;

    iput-object p2, p0, LV1/c0;->i:LD2/a;

    iput-object p3, p0, LV1/c0;->l:Ljava/lang/Object;

    iput-object p4, p0, LV1/c0;->e:Li0/f;

    iput-object p5, p0, LV1/c0;->h:Lc0/u;

    iput-boolean p6, p0, LV1/c0;->g:Z

    iput p7, p0, LV1/c0;->j:I

    iput p8, p0, LV1/c0;->k:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    iget v0, p0, LV1/c0;->d:I

    packed-switch v0, :pswitch_data_0

    move-object v7, p1

    check-cast v7, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/c0;->j:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v8

    iget-object v1, p0, LV1/c0;->e:Li0/f;

    iget-object v6, p0, LV1/c0;->i:LD2/a;

    iget v9, p0, LV1/c0;->k:I

    iget-object v2, p0, LV1/c0;->f:Ljava/lang/String;

    iget-object p1, p0, LV1/c0;->l:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, Li0/f;

    iget-boolean v4, p0, LV1/c0;->g:Z

    iget-object v5, p0, LV1/c0;->h:Lc0/u;

    invoke-static/range {v1 .. v9}, Landroid/support/v4/media/session/b;->f(Li0/f;Ljava/lang/String;Li0/f;ZLc0/u;LD2/a;LJ/p;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    move-object v6, p1

    check-cast v6, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/c0;->j:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v7

    iget-boolean v5, p0, LV1/c0;->g:Z

    iget v8, p0, LV1/c0;->k:I

    iget-object v0, p0, LV1/c0;->f:Ljava/lang/String;

    iget-object v1, p0, LV1/c0;->i:LD2/a;

    iget-object p1, p0, LV1/c0;->l:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, LV/q;

    iget-object v3, p0, LV1/c0;->e:Li0/f;

    iget-object v4, p0, LV1/c0;->h:Lc0/u;

    invoke-static/range {v0 .. v8}, LV1/C0;->t(Ljava/lang/String;LD2/a;LV/q;Li0/f;Lc0/u;ZLJ/p;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
