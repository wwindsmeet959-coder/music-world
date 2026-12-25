.class public final Lu0/X;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:Lu0/Z;

.field public final synthetic f:LV/p;

.field public final synthetic g:Lu0/d;

.field public final synthetic h:J

.field public final synthetic i:Lu0/r;

.field public final synthetic j:Z

.field public final synthetic k:Z


# direct methods
.method public constructor <init>(Lu0/Z;LV/p;Lu0/d;JLu0/r;ZZ)V
    .locals 0

    iput-object p1, p0, Lu0/X;->e:Lu0/Z;

    iput-object p2, p0, Lu0/X;->f:LV/p;

    iput-object p3, p0, Lu0/X;->g:Lu0/d;

    iput-wide p4, p0, Lu0/X;->h:J

    iput-object p6, p0, Lu0/X;->i:Lu0/r;

    iput-boolean p7, p0, Lu0/X;->j:Z

    iput-boolean p8, p0, Lu0/X;->k:Z

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 10

    iget-object v0, p0, Lu0/X;->g:Lu0/d;

    invoke-virtual {v0}, Lu0/d;->a()I

    move-result v0

    iget-object v1, p0, Lu0/X;->f:LV/p;

    invoke-static {v1, v0}, Lu0/f;->e(Lu0/m;I)LV/p;

    move-result-object v3

    iget-wide v5, p0, Lu0/X;->h:J

    iget-object v7, p0, Lu0/X;->i:Lu0/r;

    iget-object v2, p0, Lu0/X;->e:Lu0/Z;

    iget-object v4, p0, Lu0/X;->g:Lu0/d;

    iget-boolean v8, p0, Lu0/X;->j:Z

    iget-boolean v9, p0, Lu0/X;->k:Z

    invoke-virtual/range {v2 .. v9}, Lu0/Z;->Y0(LV/p;Lu0/d;JLu0/r;ZZ)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0
.end method
