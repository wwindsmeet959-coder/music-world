.class public final synthetic LV1/Y3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:F

.field public final synthetic e:Z

.field public final synthetic f:LD2/c;

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(FZLD2/c;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LV1/Y3;->d:F

    iput-boolean p2, p0, LV1/Y3;->e:Z

    iput-object p3, p0, LV1/Y3;->f:LD2/c;

    iput p4, p0, LV1/Y3;->g:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p2, p0, LV1/Y3;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-boolean v0, p0, LV1/Y3;->e:Z

    iget-object v1, p0, LV1/Y3;->f:LD2/c;

    iget v2, p0, LV1/Y3;->d:F

    invoke-static {v2, v0, v1, p1, p2}, LV1/g4;->i(FZLD2/c;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
