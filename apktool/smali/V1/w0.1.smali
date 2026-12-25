.class public final synthetic LV1/w0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Li0/f;

.field public final synthetic e:LD2/a;

.field public final synthetic f:LV/q;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Z

.field public final synthetic i:Z

.field public final synthetic j:F

.field public final synthetic k:F

.field public final synthetic l:Lc0/u;

.field public final synthetic m:Z

.field public final synthetic n:I

.field public final synthetic o:I


# direct methods
.method public synthetic constructor <init>(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZII)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/w0;->d:Li0/f;

    iput-object p2, p0, LV1/w0;->e:LD2/a;

    iput-object p3, p0, LV1/w0;->f:LV/q;

    iput-object p4, p0, LV1/w0;->g:Ljava/lang/String;

    iput-boolean p5, p0, LV1/w0;->h:Z

    iput-boolean p6, p0, LV1/w0;->i:Z

    iput p7, p0, LV1/w0;->j:F

    iput p8, p0, LV1/w0;->k:F

    iput-object p9, p0, LV1/w0;->l:Lc0/u;

    iput-boolean p10, p0, LV1/w0;->m:Z

    iput p11, p0, LV1/w0;->n:I

    iput p12, p0, LV1/w0;->o:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    move-object v10, p1

    check-cast v10, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/w0;->n:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v11

    iget-object v0, p0, LV1/w0;->d:Li0/f;

    iget-boolean v9, p0, LV1/w0;->m:Z

    iget v12, p0, LV1/w0;->o:I

    iget-object v1, p0, LV1/w0;->e:LD2/a;

    iget-object v2, p0, LV1/w0;->f:LV/q;

    iget-object v3, p0, LV1/w0;->g:Ljava/lang/String;

    iget-boolean v4, p0, LV1/w0;->h:Z

    iget-boolean v5, p0, LV1/w0;->i:Z

    iget v6, p0, LV1/w0;->j:F

    iget v7, p0, LV1/w0;->k:F

    iget-object v8, p0, LV1/w0;->l:Lc0/u;

    invoke-static/range {v0 .. v12}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
