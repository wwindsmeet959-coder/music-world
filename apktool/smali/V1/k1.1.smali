.class public final synthetic LV1/k1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Z

.field public final synthetic e:Z

.field public final synthetic f:F

.field public final synthetic g:I

.field public final synthetic h:LD2/a;

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(ZZFILD2/a;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LV1/k1;->d:Z

    iput-boolean p2, p0, LV1/k1;->e:Z

    iput p3, p0, LV1/k1;->f:F

    iput p4, p0, LV1/k1;->g:I

    iput-object p5, p0, LV1/k1;->h:LD2/a;

    iput p6, p0, LV1/k1;->i:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    move-object v5, p1

    check-cast v5, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/k1;->i:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v6

    iget v3, p0, LV1/k1;->g:I

    iget-object v4, p0, LV1/k1;->h:LD2/a;

    iget-boolean v0, p0, LV1/k1;->d:Z

    iget-boolean v1, p0, LV1/k1;->e:Z

    iget v2, p0, LV1/k1;->f:F

    invoke-static/range {v0 .. v6}, LG2/a;->b(ZZFILD2/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
