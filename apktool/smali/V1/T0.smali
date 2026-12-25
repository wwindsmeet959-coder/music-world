.class public final synthetic LV1/T0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:LV1/j4;

.field public final synthetic f:LV1/S2;

.field public final synthetic g:Ljava/util/List;

.field public final synthetic h:Z

.field public final synthetic i:Z

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:LV/q;

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;LV1/j4;LV1/S2;Ljava/util/List;ZZLjava/lang/String;LV/q;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/T0;->d:Ljava/util/List;

    iput-object p2, p0, LV1/T0;->e:LV1/j4;

    iput-object p3, p0, LV1/T0;->f:LV1/S2;

    iput-object p4, p0, LV1/T0;->g:Ljava/util/List;

    iput-boolean p5, p0, LV1/T0;->h:Z

    iput-boolean p6, p0, LV1/T0;->i:Z

    iput-object p7, p0, LV1/T0;->j:Ljava/lang/String;

    iput-object p8, p0, LV1/T0;->k:LV/q;

    iput p9, p0, LV1/T0;->l:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    move-object v8, p1

    check-cast v8, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/T0;->l:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v9

    iget-object v6, p0, LV1/T0;->j:Ljava/lang/String;

    iget-object v7, p0, LV1/T0;->k:LV/q;

    iget-object v0, p0, LV1/T0;->d:Ljava/util/List;

    iget-object v1, p0, LV1/T0;->e:LV1/j4;

    iget-object v2, p0, LV1/T0;->f:LV1/S2;

    iget-object v3, p0, LV1/T0;->g:Ljava/util/List;

    iget-boolean v4, p0, LV1/T0;->h:Z

    iget-boolean v5, p0, LV1/T0;->i:Z

    invoke-static/range {v0 .. v9}, LE1/b;->l(Ljava/util/List;LV1/j4;LV1/S2;Ljava/util/List;ZZLjava/lang/String;LV/q;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
