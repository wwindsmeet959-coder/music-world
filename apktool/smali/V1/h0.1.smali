.class public final synthetic LV1/h0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:F

.field public final synthetic e:LD2/c;

.field public final synthetic f:LV/q;

.field public final synthetic g:LK2/a;

.field public final synthetic h:Z

.field public final synthetic i:F

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(FLD2/c;LV/q;LK2/a;ZFII)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LV1/h0;->d:F

    iput-object p2, p0, LV1/h0;->e:LD2/c;

    iput-object p3, p0, LV1/h0;->f:LV/q;

    iput-object p4, p0, LV1/h0;->g:LK2/a;

    iput-boolean p5, p0, LV1/h0;->h:Z

    iput p6, p0, LV1/h0;->i:F

    iput p7, p0, LV1/h0;->j:I

    iput p8, p0, LV1/h0;->k:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    move-object v6, p1

    check-cast v6, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/h0;->j:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v7

    iget v5, p0, LV1/h0;->i:F

    iget v8, p0, LV1/h0;->k:I

    iget v0, p0, LV1/h0;->d:F

    iget-object v1, p0, LV1/h0;->e:LD2/c;

    iget-object v2, p0, LV1/h0;->f:LV/q;

    iget-object v3, p0, LV1/h0;->g:LK2/a;

    iget-boolean v4, p0, LV1/h0;->h:Z

    invoke-static/range {v0 .. v8}, LV1/C0;->m(FLD2/c;LV/q;LK2/a;ZFLJ/p;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
