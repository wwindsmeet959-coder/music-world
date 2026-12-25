.class public final synthetic LV1/u0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:LV/q;

.field public final synthetic e:F

.field public final synthetic f:Lt/Z;

.field public final synthetic g:F

.field public final synthetic h:F

.field public final synthetic i:LR/a;

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(LV/q;FLt/Z;FFLR/a;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/u0;->d:LV/q;

    iput p2, p0, LV1/u0;->e:F

    iput-object p3, p0, LV1/u0;->f:Lt/Z;

    iput p4, p0, LV1/u0;->g:F

    iput p5, p0, LV1/u0;->h:F

    iput-object p6, p0, LV1/u0;->i:LR/a;

    iput p7, p0, LV1/u0;->j:I

    iput p8, p0, LV1/u0;->k:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    move-object v6, p1

    check-cast v6, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/u0;->j:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v7

    iget-object v5, p0, LV1/u0;->i:LR/a;

    iget v8, p0, LV1/u0;->k:I

    iget-object v0, p0, LV1/u0;->d:LV/q;

    iget v1, p0, LV1/u0;->e:F

    iget-object v2, p0, LV1/u0;->f:Lt/Z;

    iget v3, p0, LV1/u0;->g:F

    iget v4, p0, LV1/u0;->h:F

    invoke-static/range {v0 .. v8}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
