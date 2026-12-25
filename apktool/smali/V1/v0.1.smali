.class public final synthetic LV1/v0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:LD2/a;

.field public final synthetic f:LV/q;

.field public final synthetic g:Li0/f;

.field public final synthetic h:Li0/f;

.field public final synthetic i:Z

.field public final synthetic j:Z

.field public final synthetic k:Z

.field public final synthetic l:Z

.field public final synthetic m:Z

.field public final synthetic n:I

.field public final synthetic o:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZII)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/v0;->d:Ljava/lang/String;

    iput-object p2, p0, LV1/v0;->e:LD2/a;

    iput-object p3, p0, LV1/v0;->f:LV/q;

    iput-object p4, p0, LV1/v0;->g:Li0/f;

    iput-object p5, p0, LV1/v0;->h:Li0/f;

    iput-boolean p6, p0, LV1/v0;->i:Z

    iput-boolean p7, p0, LV1/v0;->j:Z

    iput-boolean p8, p0, LV1/v0;->k:Z

    iput-boolean p9, p0, LV1/v0;->l:Z

    iput-boolean p10, p0, LV1/v0;->m:Z

    iput p11, p0, LV1/v0;->n:I

    iput p12, p0, LV1/v0;->o:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    move-object v10, p1

    check-cast v10, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/v0;->n:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v11

    iget-boolean v9, p0, LV1/v0;->m:Z

    iget v12, p0, LV1/v0;->o:I

    iget-object v0, p0, LV1/v0;->d:Ljava/lang/String;

    iget-object v1, p0, LV1/v0;->e:LD2/a;

    iget-object v2, p0, LV1/v0;->f:LV/q;

    iget-object v3, p0, LV1/v0;->g:Li0/f;

    iget-object v4, p0, LV1/v0;->h:Li0/f;

    iget-boolean v5, p0, LV1/v0;->i:Z

    iget-boolean v6, p0, LV1/v0;->j:Z

    iget-boolean v7, p0, LV1/v0;->k:Z

    iget-boolean v8, p0, LV1/v0;->l:Z

    invoke-static/range {v0 .. v12}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
