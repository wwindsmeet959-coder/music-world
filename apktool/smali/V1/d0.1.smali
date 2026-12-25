.class public final synthetic LV1/d0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:LV/q;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:LD2/a;

.field public final synthetic i:Li0/f;

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;Li0/f;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/d0;->d:Ljava/lang/String;

    iput-object p2, p0, LV1/d0;->e:Ljava/lang/String;

    iput-object p3, p0, LV1/d0;->f:LV/q;

    iput-object p4, p0, LV1/d0;->g:Ljava/lang/String;

    iput-object p5, p0, LV1/d0;->h:LD2/a;

    iput-object p6, p0, LV1/d0;->i:Li0/f;

    iput p7, p0, LV1/d0;->j:I

    iput p8, p0, LV1/d0;->k:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    move-object v6, p1

    check-cast v6, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/d0;->j:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v7

    iget-object v1, p0, LV1/d0;->e:Ljava/lang/String;

    iget-object v5, p0, LV1/d0;->i:Li0/f;

    iget v8, p0, LV1/d0;->k:I

    iget-object v0, p0, LV1/d0;->d:Ljava/lang/String;

    iget-object v2, p0, LV1/d0;->f:LV/q;

    iget-object v3, p0, LV1/d0;->g:Ljava/lang/String;

    iget-object v4, p0, LV1/d0;->h:LD2/a;

    invoke-static/range {v0 .. v8}, LV1/C0;->f(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;Li0/f;LJ/p;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
